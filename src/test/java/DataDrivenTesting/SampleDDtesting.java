package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDDtesting {
	 public static void main(String[] args) throws IOException {
		
	
	//get the java representation obj of the property file 
	FileInputStream fobj= new FileInputStream("C:\\Users\\Malleshwari\\OneDrive\\Desktop\\commondata.properties");
	
			
	//load all the keys by using prop file 
	Properties pobj=new Properties();
	pobj.load(fobj);
	
	
	//get the value based on key 
	
	System.out.println(pobj.getProperty("browser"));
	System.out.println(pobj.getProperty("url"));
	System.out.println(pobj.getProperty("username"));
	System.out.println(pobj.getProperty("password"));
	
}
}
