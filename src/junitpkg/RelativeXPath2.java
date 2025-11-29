package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class RelativeXPath2 {
	
	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		
		driver= new EdgeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize()	;
	}
		
	@Test
	public void loginProperty() {
	
		
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("asv4567");
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
		
	
	}
	
	@After
	
	public void tearDown() {
		
		driver.close();
	
	}
	
}
