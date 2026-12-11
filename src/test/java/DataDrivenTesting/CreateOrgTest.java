package DataDrivenTesting;

import java.io.FileInputStream;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		FileInputStream fobj = new FileInputStream("C:\\Users\\Malleshwari\\OneDrive\\Desktop\\commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fobj);
		String Browser = pobj.getProperty("browser");
		String Url = pobj.getProperty("url");
		String username = pobj.getProperty("username");
		String password = pobj.getProperty("password");
		
		Random random =new Random();
		int randomint=random.nextInt(1000);
		
		
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Malleshwari\\OneDrive\\Desktop\\Automatin Testing\\DDTExcel.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
	  String OrgName= row.getCell(2).toString()+ randomint;
	  wb.close();
	
//		Scanner s=new Scanner(System.in);
//		String browser=s.next();
//		System.out.println("browsername");
		Browser="chrome";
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
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//td[@class='tabUnSelected'])[3]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(OrgName);
		driver.findElement(By.xpath("(//input[@name='button'])[1]")).click();	
		Thread.sleep(2000);
		driver.quit();
		

	}

}
