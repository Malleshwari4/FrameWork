package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class EexecuteNonSelectQuery {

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
		  int res=stat.executeUpdate("insert into user_summary values('oiuytr','12','32)")  ;
		  System.out.println(res);
		 //step5 : close the connection
		
	}
}
