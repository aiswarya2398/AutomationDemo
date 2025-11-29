package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class RediffLoginPg {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		
	}
	
	@Test
	 public void rediffLogin()
	 {
		//new registration
		
		driver.findElement(By.xpath("html/body/div[2]/div[1]/div[1]/div[2]/div[3]/p")).click();
		
		// choose rediffmail
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("aishu2345");
		
		//checkavilability
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[4]/input")).click();
	 }
	
	@After
	public void teardown() {
		driver.close();
	}

}
