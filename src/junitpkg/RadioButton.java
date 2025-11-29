package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioButton {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void radioButton() {
		
		boolean b =driver.findElement(By.xpath("//*[@name='register_mail']/div/div[9]/div/label[1]/input")).isSelected();
		if(b)
		{
			System.out.println("Gender selected");
		}
		else
		{
			System.out.println("Not selected");
		}
		
	}
	
	

}
