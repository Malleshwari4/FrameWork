package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RedBus {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.findElement(By.xpath("//input[@placeholder='Leaving From']")).sendKeys("HYderabad");
		Thread.sleep(3000);
		Select sl=new Select(driver.findElement(By.xpath("//input[@placeholder='Leaving From']")));
		sl.selectByValue("Hyderabad");
		Thread.sleep(3000);	
		
	
	
	}

}
