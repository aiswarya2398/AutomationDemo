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

public class ResponseCodeFB {
	
	
	EdgeDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new EdgeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	
	public void ResponseCode() throws Exception {
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		for(WebElement ele:li)
		{
			String link=ele.getAttribute("href");
			verifyRc(link);
		}
	
	}
	private void verifyRc(String link) throws Exception {
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection) ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		if(responseCode==200)
		{
			System.out.println(link+"---------------->is successful link");
		}
		else if(responseCode==404)
		{
			System.out.println(link+"---------------->is Broken links");
		}
		else
		{
			System.out.println(link+"--------------->Other links");
		}
		
		
	}
}
	
