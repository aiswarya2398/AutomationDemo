package testngpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
	
	EdgeDriver driver;
	
	@BeforeTest
	public void SetUp() {
		driver=new EdgeDriver();
		
	}
	@Test
	public void roboPg() throws AWTException , InterruptedException{
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
		Thread.sleep(2000);
		fileUpload("F:\\SOFTWARE TESTING\\BASIC PROGRAMS.docx");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"processTask\"]")).click();
		
		
		
	}
	private void fileUpload(String filepath) throws AWTException {
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.delay(2000);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		robo.delay(2000);
		
		
		
		
	}
	
	
	

}
