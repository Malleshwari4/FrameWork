package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.protocol.Resultset;
import com.mysql.jdbc.Driver;

public class ExecuteSelectQuery {
	public static void main(String[] args) throws SQLException {
		
		//Step1: (Drivermanger )load/(registerDriver)register the daatabase driver
		//want to load the sql
		//register my sql driver 
		//import the driver (class)
		
		Driver driverRef= new Driver();
		DriverManager.registerDriver(driverRef);
		
		//step2: connect to database
	  Connection conn= DriverManager.getConnection("Jdbc:mysql://localhost:3307/sys", "root","Malleshwari_01");
		 System.out.println("Done");
		 
		 //step3:create sql statement
		 
		 Statement stat= conn.createStatement();
		 //stpe4: execute select query & get result 
		 //executeQuoery connect to mysql and practice
		  ResultSet res= stat.executeQuery("select * from user_summary");
		  //  .next():captures first row 
		  //getstring(index): captures first coloumn data
		  //to capture all the content we can use for loop or while loop
		  while (res.next()){
			System.out.println(res.getString(1)+"\t"+res.getString(2)+"\t"+res.getString(3));
			
		}
		  res.next();
		 //step5 : close the connection
		
	}

}
