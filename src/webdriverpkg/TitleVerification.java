package webdriverpkg;

import org.openqa.selenium.edge.EdgeDriver;

public class TitleVerification {

	public static void main(String[] args) {
	
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String expTitle="GOOGLE";
		String actualTitle=driver.getTitle();// to get title of any web page
		System.out.println(actualTitle);
		
		if(expTitle.equalsIgnoreCase(actualTitle))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}

}
