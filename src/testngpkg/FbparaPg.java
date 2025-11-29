package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FbparaPg {
	
	EdgeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("http://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Parameters({"username","password"})
	@Test
	public void loginFb(String username,String password) {
		
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
	}
}
