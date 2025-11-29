package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonPg {
	
	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://www.amazon.in/s?k=phones&crid=2C427M76QKTJD&sprefix=%2Caps%2C652&ref=nb_sb_ss_recent_1_0_recent");
		driver.manage().window().maximize();
		
	}
	 
	@Test
	
	public void SearchAmaZonen() {
		
		driver.findElement(By.xpath("//*[contains(@id,'twotabsearchtextbox')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//*[contains(@id,'nav-search-submit-button')]")).click()	;
		driver.findElement(By.name("submit-addToCart")).click();
		driver.findElement(By.id("nav-cart-count")).click();
		
		}
}
