package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaPropertyLogin {
	
	EdgeDriver driver;
	String link="https://keralaproperty.in/member/login/";
	
	
	@Before
	public void setUp() {
		 driver=new EdgeDriver();
		 driver.get("https://keralaproperty.in/member/login/");
		 driver.manage().window().maximize();
		 
		 
		 }
	@Test
	public void loginProperty() {
		driver.findElement(By.name("ulogin")).sendKeys("aiswaryanr23@gmail.com");
		driver.findElement(By.name("upass")).sendKeys("a12345");
		driver.findElement(By.id("sub_logbtn")).click();
		String url=driver.getCurrentUrl();
		if(url.equals(link))
		{
			System.out.println("Successful login");
		}
		else 
		{
			System.out.println("Error");
		}
		 String title=driver.getTitle();
		 System.out.print("Page Title="+title);
		WebElement logo=driver.findElement(By.xpath("/html/body/header/div[2]/div/a/img"));
		 Boolean logoPresent=logo.isDisplayed();
		
		 if(logoPresent==true) 
		 {
			System.out.println("Logo is present");
		 }
		else
		{
			System.out.println("Logo is not present");
		}
		
		 
		 WebElement dis=driver.findElement(By.xpath("//a[@class=\"dropdown-toggle\"]"));
			Select d=new Select(dis);
			d.selectByValue("Ernakulam");
			
		
	}
	
	
}
