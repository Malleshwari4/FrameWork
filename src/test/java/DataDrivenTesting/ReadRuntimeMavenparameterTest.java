package DataDrivenTesting;

import org.testng.annotations.Test;

public class ReadRuntimeMavenparameterTest {
	
	@Test
	public void runTimeParameterTest() {
		String url=System.getProperty("url");
		System.out.println("Env Data====>"+url);
		
	}

}
