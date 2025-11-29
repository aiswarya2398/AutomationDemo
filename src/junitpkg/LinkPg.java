package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkPg {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		
		driver= new EdgeDriver();
		driver.get("http://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	
	public void linkCount() {
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkCount=li.size();
		System.out.println("Total no of links present="+linkCount); 
			
	}
	
	@After
	
	public void tearDown() {
		driver.close();
	}
	

}
