package TestNG;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
import com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers;

import FileUtility.ExcelUtility;

public class Dataprovider2 {
	

	@Test(dataProvider = "getData")
	public void Login(String Name, String Email, String phone, String Add, String value) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		wlib.waitForPageToLoad(driver);
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(Name);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(Email);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys(phone);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys(Add);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='female']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='thursday']")).click();
		wlib.selectByValue(driver.findElement(By.xpath("//select[@id='country']")), value);
		wlib.DragandDrop(driver, driver.findElement(By.xpath("(//option[@value='red'])[1]")),
				driver.findElement(By.xpath("(//option[@value='red'])[2]")));
		wlib.DragandDrop(driver, driver.findElement(By.xpath("//option[@value='cat']")),
				driver.findElement(By.xpath("//option[@value='dog']")));
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		driver.findElement(By.xpath("//span[@class='ui-datepicker-month']/ancestor::div[3]//a[text()='18']")).click();
	}

	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {

		Object[][] obj = new Object[1][5];

		obj[0][0] = "Mahesh";
		obj[0][1] = "mahesh@gmail.com";
		obj[0][2] = "9875787568";
		obj[0][3] = "Jntu,Hyd";
		obj[0][4] = "india";

		return obj;
	}

}
