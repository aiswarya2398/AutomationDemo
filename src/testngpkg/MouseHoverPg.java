package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseHoverPg {

	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_1jyasdi57f_e&adgrpid=155259815713&hvpone=&hvptwo=&hvadid=674893540040&hvpos=&hvnetw=g&hvrand=973655422771603998&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040212&hvtargid=kwd-1127540376&hydadcr=14451_2316416&gad_source=1");
		driver.manage().window().maximize();
		}
	@Test
	public void MouseHover() {
		
		WebElement mouse=driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a"));
		
		Actions act=new Actions(driver);
		act.moveToElement(mouse).perform();
		mouse.click();
		
		driver.findElement(By.xpath("//*[@id=\"nav-al-your-account\"]/ul/li[1]/a/span")).click();
		
	}
	
}
