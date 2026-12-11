package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import com.mysql.jdbc.Driver;

public class SampleUniteTestCaseBackend {

	@Test
	public void ProjectCheckTest() throws SQLException {
		String ExpectedProj = "background";
		boolean flag = false;

		// Step1: (Drivermanger )load/(registerDriver)register the database driver
		
		// we need to declare in try and catch and finallu=y because if any exeception occur
		//get connection will create a obj in database because of exception it will be closed 
		//so that we will use try and catch if close method should be written in finally irrespective 
		//of try and catch it will close the connection  

		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);

		// step2: connect to database
		Connection conn = DriverManager.getConnection("Jdbc:mysql://localhost:3307/sys", "root", "Malleshwari_01");
		System.out.println("Done");

		// step3:create sql statement

		Statement stat = conn.createStatement();
		// stpe4: execute select query & get result

		ResultSet res = stat.executeQuery("select * from user_summary");
		// .next():captures first row
		// getstring(index): captures first coloumn data
		// to capture all the content we can use for loop or while loop
		while (res.next()) {
			String actprojectname = res.getString(1);
			if (ExpectedProj.equals(actprojectname)) {
				flag = true;
				System.out.println("expected proj available");
			}

		}
		if (flag == false) {
			System.out.println("expected proj is not available");
			Assert.fail();
		}

	}

}
