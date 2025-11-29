package webdriverpkg;

import org.openqa.selenium.edge.EdgeDriver;

public class PageSoursePg {

	public static void main(String[] args) {
		
		EdgeDriver driver=new EdgeDriver();
		 driver.get("https://www.google.com/");
		 driver.manage().window().maximize();
		 String pageSrc=driver.getPageSource();
		 
		 if(pageSrc.contains("Gmail"))
		 {
			 System.out.println("Text Present");
		 }
		 else
		 {
			 System.out.println("Text missing");
		 }
		 		

	}

}
