package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class LocatorsPg {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("http://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void locateXPath()//absolute xpath
	{
		driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input")).sendKeys("abcd123@gmail");
		driver.findElement(By.id("pass")).sendKeys("abc");
		driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[2]/button")).click();
	}
	
	
}
