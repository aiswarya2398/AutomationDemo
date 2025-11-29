package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoPg {
	
	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu_html");
		driver.manage().window().maximize();
		}
	@Test
	public void Mouse() {
		
		
		WebElement rightClick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		WebElement doubleClick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/u1/li[1]"));
		Actions act=new Actions(driver);
		act.contextClick(rightClick).perform();
		edit.click();
		driver.switchTo().alert().accept();
		act.doubleClick(doubleClick).perform();
		Alert a=driver.switchTo().alert();
		String alertText=a.getText();
		System.out.println(alertText);
	}

}
