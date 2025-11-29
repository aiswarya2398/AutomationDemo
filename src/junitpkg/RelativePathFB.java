package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class RelativePathFB {
	
	EdgeDriver driver;
	
	@Before
	public void setup() {
		
		driver=new EdgeDriver();
		driver.get("http://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginFB() {
		 
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abce@gmail.com");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("abc23");
		driver.findElement(By.xpath("//button[@name='login']")).click();
	}
	
	@After
	public void terDown() {
		
		driver.close();
	}
	

}
