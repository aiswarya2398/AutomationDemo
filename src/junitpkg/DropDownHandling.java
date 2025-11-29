package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;


public class DropDownHandling {
	
	EdgeDriver driver;
	
	@Before
	
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void dropDown() {
		
		WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select dayDtls=new Select(day);
		dayDtls.selectByValue("23");
		
		WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select monthDtls=new Select(month);
		monthDtls.selectByVisibleText("JAN");
		
		WebElement year=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select yearDtls=new Select(year);
		yearDtls.selectByVisibleText("1998");
		
	}

}
