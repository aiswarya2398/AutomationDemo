package testngpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BrokenPg {
		EdgeDriver driver;
	
	@BeforeTest
	
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://santamonicaedu.in");
		driver.manage().window().maximize();
		
	}
	@Test
	public void responseCode() throws Exception {
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		for(WebElement ele:li)
		{
			String link=ele.getAttribute("href");
			verifyResCode(link);
		}
	}
	private void verifyResCode(String link) throws Exception {
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		 if(responseCode==404)
		{
			System.out.println(link+"-------------->is broken link");
		}
		 else if(responseCode==200) {
			 
			 System.out.println(link+"-------------->is successful link");
		 }
		 else
		 {
			 System.out.println(link+"------->other Link");
		 }
		
	}

}
