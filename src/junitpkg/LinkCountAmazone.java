package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkCountAmazone {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://www.amazon.in/s?k=phones&crid=2C427M76QKTJD&sprefix=%2Caps%2C652&ref=nb_sb_ss_recent_1_0_recent");
		driver.manage().window().maximize()	;
		
	}
	
	@Test
	public void linkAmzone() {
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkCount=li.size();
		System.out.println("Total no of link presnt="+linkCount);
		
	}
	
	@After
	public void tearDown() {
		driver.close();
	}

}
