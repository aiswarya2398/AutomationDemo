package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RediffPg {

	EdgeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void link() {
		
		List<WebElement >li=driver.findElements(By.tagName("src"));
		int linkCount=li.size();
		if(linkCount==30)
		{
			System.out.println("Total Link is 30");
		}
		else if(linkCount>30)
		{
			System.out.println("Total link is more than 30");
		}
		else
		{
			System.out.println("Total link less than 30");
		}
		
		WebElement create=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div/h2"));
		String text=create.getText();
			System.out.println(text);
		
		 Boolean textPresent=create.isDisplayed();
			
		 if(textPresent==true) 
		 {
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("Text is not present");
		}
		
	}
}


