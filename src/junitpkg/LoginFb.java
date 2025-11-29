package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginFb {

	EdgeDriver driver;
	
	@Before
	
	public void setup() {
		
		driver =new EdgeDriver();
		driver.get("http://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginfb() {
		
		driver.findElement(By.id("email")).sendKeys("abcd@email.com");
		driver.findElement(By.id("pass")).sendKeys("abc@1234");
		driver.findElement(By.name("login")).click();
	}
	
	@After
	
	public void tearDown()
	{
		driver.close();
	}
	
	
}
