package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class SeleniumTestReaddataFromRunTime {

	@Test
	public void SleniumTest() throws IOException{

//		pobj.load(fobj);
//		String Browser = 
//		String Url =
		String username = 
		String password = 
		
//		Random random =new Random();
//		int randomint=random.nextInt(1000);
		
		String Browser="chrome";
		WebDriver driver = null;
		if(Browser.equals("chrome")){
			driver=new ChromeDriver();
		}else if(Browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(Browser.equals("edge")) {
			driver= new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		
		driver.get(Url);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
		
		driver.quit();
	}
}
