package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AlertPg {

	EdgeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("file:///C:/Users/HP/Documents/alert.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void alert() throws Exception {
		
		WebElement displayButton=driver.findElement(By.xpath("/html/body/input[1]"));
		displayButton.click();
		Thread.sleep(3000);
		Alert a=driver.switchTo().alert();
		String alertText=a.getText();
		System.out.println(alertText);
		a.accept();//accept(),dismiss()
		WebElement firstName=driver.findElement(By.xpath("/html/body/input[2]"));
		firstName.sendKeys("AISWARYA");
		WebElement lastName=driver.findElement(By.xpath("/html/body/input[3]"));
		lastName.sendKeys("Nidhish");
		
		
	}
	
}
