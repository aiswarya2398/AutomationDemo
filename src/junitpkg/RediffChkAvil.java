package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RediffChkAvil {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void chkAvil() { //to print text of checkAvailbilty
		
		WebElement chkButton=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		String btn=chkButton.getAttribute("value");
		System.out.println(btn);
	}
	

}
