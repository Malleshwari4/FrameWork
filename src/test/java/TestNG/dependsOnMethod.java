package TestNG;

import org.testng.annotations.Test;

public class dependsOnMethod {
	
//	@Test
//	public void createOrderTest() {
//	System.out.println("Execute createOrderTest===123");
//	}
//	
//	@Test (dependsOnMethods = "createOrderTest")
//	public void billingAnOrderTest() {
//	System.out.println("Execute billingAnOrderTest===123");
//	}
	
	@Test
	public void createContactTest() {
	System.out.println("Execute createContactTest-->HDFC ");
	}
	
	@Test(dependsOnMethods = "createContactTest")
	public void modifyContactTest() {
	System.out.println("Execute modifyContactTest--> HDFC-->ICICI");
	}
	
	@Test(dependsOnMethods = "modifyContactTest",invocationCount=3)
	public void deleteContactTest() {
	System.out.println("Execute deleteContactTest-->ICICI");
	}
}
