package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class TryAndCatchDataBase {
	public static void main(String[] args) throws SQLException {
		// we need to declare in try and catch and finallu=y because if any exeception occur
		//get connection will create a obj in database because of exception it will be closed 
		//so that we will use try and catch if close method should be written in finally irrespective 
		//of try and catch it will close the connection 
		Connection conn = null;
		// Step1: (Drivermanger )load/(registerDriver)register the daatabase driver

		try {
			Driver driverRef = new Driver();
			DriverManager.registerDriver(driverRef);

			// step2: connect to database
			conn = DriverManager.getConnection("Jdbc:mysql://localhost:3307/sys", "root", "Malleshwari_01");
			System.out.println("Done");

			// step3:create sql statement

			Statement stat = conn.createStatement();
			// stpe4: execute select query & get result
			// executeQuoery connect to mysql and practice
			ResultSet res = stat.executeQuery("select * from user_summary");
			// .next():captures first row
			// getstring(index): captures first coloumn data
			// to capture all the content we can use for loop or while loop
			while (res.next()) {
				System.out.println(res.getString(1) + "\t" + res.getString(2) + "\t" + res.getString(3));

			}
		} catch (Exception e) {
			System.out.println("handle Exception");
		} finally {
			conn.close();
		}

	}
}
