package webdriverpkg;

import org.openqa.selenium.edge.EdgeDriver;

public class Program1 {
	
	public static void main(String[] args) {
		
		EdgeDriver driver=new EdgeDriver();
		 driver.get("https://www.google.com/");// to load url
		 driver.close();// to close current window
		 driver.quit();// to close entire  window
}
}
