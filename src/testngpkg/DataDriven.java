package testngpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven {
	
EdgeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void dataDrivenTestM() throws IOException, InterruptedException 
	{
		
		driver.get("http://www.facebook.com/");
		//Thread.sleep(2000);
		FileInputStream fil= new FileInputStream("‪‪‪‪F:\\SOFTWARE TESTING\\Book1.xlsx");
		Thread.sleep(2000);
		XSSFWorkbook wb=new XSSFWorkbook(fil); 
		XSSFSheet sht=wb.getSheet("Sheet1");
		int rowCnt=sht.getLastRowNum();
		
		for(int i=1;i<=rowCnt;i++)
		{
			String username=sht.getRow(i).getCell(0).getStringCellValue();
			System.out.println("User Name  :"+username);
			String password=sht.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Password  :"+password);
			
			driver.findElement(By.name("email")).clear();//("email")).clear();
			driver.findElement(By.name("email")).sendKeys(username);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(password);
			driver.findElement(By.name("login")).click();
			
		}
		
		}
	
	

}



