package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class AssertPg {

	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("http://www.ebay.com/");
	}
	@Test
	public void titleVerification() {
		String expTitle="ebay";
		String actTitle=driver.getTitle();
		Assert.assertEquals(expTitle,actTitle);
		
	}
	@Test
	public void logoVerification() {
		
		boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]")).isDisplayed();
		Assert.assertTrue(logo);	 
	}
}


