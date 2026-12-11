package DataDrivenTesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromjson {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		
		//step1: parse json physcial file into java obj using json parse class
		JSONParser parse= new JSONParser();
		
		//covert java object into json object using downcasting  this convertion is mandatory because 
		//of this reading data from json object is easy exactly similar to hashmap
		
		Object obj=parse.parse(new FileReader("C:\\Users\\Malleshwari\\OneDrive\\Desktop\\appdata.json"));
		
		//step2:convert java obj into json object using downcasting
		JSONObject map= (JSONObject)obj;
		
		// pas key get value by using get method
		System.out.println(map.get("url"));		
		
	}

}
