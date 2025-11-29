package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class RediffResponseCode {
	
	EdgeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new EdgeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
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
		if(responseCode==200)
		{
			System.out.println(link+"-------------->is sucessful link");
		}
		else if(responseCode==404)
		{
			System.out.println(link+"-------------->is broken link");
		}
		else
		{
			System.out.println(link+"-------------->is other link");
		}
	}
	

}
