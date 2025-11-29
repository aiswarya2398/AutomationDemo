package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.edge.EdgeDriver;

public class JunitDemoPg {

	EdgeDriver driver;
	
	@Before
	
	public void setup() {
		
		driver =new EdgeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void titleverification() {
		
		String expTitle="GOOGLE";
		String actualTitle=driver.getTitle();
		if(expTitle.equalsIgnoreCase(actualTitle))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
	
	@After
	
	public void teardown() {
		driver.close();
	}
	
}
