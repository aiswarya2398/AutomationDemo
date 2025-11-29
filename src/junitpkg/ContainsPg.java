package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class ContainsPg {
	
	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	
	public void contains() {
		
		driver.findElement(By.xpath("//*[contains(@name,'name')]")).sendKeys("Aiswarya");
		driver.findElement(By.xpath("//*[contains(@name,'login')]")).sendKeys("aishu1234");
		driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
		
	}
	
	@After
	public void tearDown() {
		
		driver.close();
	}
	

}
