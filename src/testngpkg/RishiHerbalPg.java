package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RishiHerbalPg {
	
	EdgeDriver driver;

	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.get("http://rishiherbalindia.linkers.store/");
		driver.manage().window().maximize();
	}
	@Parameters({"username","password"})
	@Test
	public void login(String username,String password) {
		
			
			driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
			driver.findElement(By.xpath("")).sendKeys(username);
			driver.findElement(By.id("pass")).sendKeys(password);
			driver.findElement(By.name("login")).click();
		}
	}

