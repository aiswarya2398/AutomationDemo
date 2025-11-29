package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragDropPg {

	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		}
	@Test
	public  void dragDrop() {
		
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement debitAccount=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement debitAmt=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		WebElement sale=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement creditAccount=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement creditamt=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		WebElement bankamt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		
		WebElement saleamt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		Actions act=new Actions(driver);
		act.dragAndDrop(bank, debitAccount);
		act.dragAndDrop(bankamt, debitAmt);
		act.dragAndDrop(sale,creditAccount);
		act.dragAndDrop(saleamt, creditamt);
		act.perform();
		WebElement button=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		System.out.println(button.getText());
		
		
	}
}
