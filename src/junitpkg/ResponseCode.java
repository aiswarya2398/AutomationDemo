package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class ResponseCode {
	
	String link="https://www.facebook.com/";
	
	@Test
	public void resopnseCode() throws Exception {
		
		URI ob=new URI(link);
		HttpURLConnection con =(HttpURLConnection)ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		System.out.println(responseCode);
		
		if(responseCode==200)
		{
			System.out.println(link+"---------------->is successful link");
		}
		else if(responseCode==404)
		{
			System.out.println("Broken links");
		}
		else
		{
			System.out.println("Other links");
		}
	}
	

}
