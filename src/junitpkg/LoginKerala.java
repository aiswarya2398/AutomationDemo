package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginKerala {

	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		driver= new EdgeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();	
		
	}
	@Test
	public void loginKa()
	{
		
		driver.findElement(By.name("ulogin")).sendKeys("abcd@email.com");
		driver.findElement(By.name("upass")).sendKeys("abc@1234");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	@After
	 public void tearDown()
	 {
			driver.close();
		}
	
}
