package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LogoPresentRediff {
	
	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void logoPresent() {//logo verification of rediffmail
		
		WebElement logo=driver.findElement(By.xpath("/html/body/div/div/div/a/img"));
		 Boolean logoPresent=logo.isDisplayed();
		
		 if(logoPresent==true) 
		 {
			System.out.println("Logo is present");
		}
		else
		{
			System.out.println("Logo is not present");
		}
	}
	
	@After
	public void tearDown() {
		driver.close();
	}
	

}
