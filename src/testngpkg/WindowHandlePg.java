package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlePg {
	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("http://demo.guru99.com/popup.php");
	}
	@Test
	public void windowHandle() {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.google.com/");
		
		ArrayList<String>li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(0));
		
	}

}
