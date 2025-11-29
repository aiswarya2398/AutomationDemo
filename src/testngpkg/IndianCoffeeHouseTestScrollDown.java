package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IndianCoffeeHouseTestScrollDown {
	
	 EdgeDriver driver;

	    @BeforeTest
	    public void setUp() {
	        driver = new EdgeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.indiancoffeehouse.com/");
	    }

	    @Test(priority = 1)
	    public void verifyLogo() {
	        WebElement logo = driver.findElement(By.xpath("/html/body/section[1]/div/div/div/div/a/img"));
	        		//(By.xpath("//img[@class='img-logo']"));
	        if (logo.isDisplayed()) {
	            System.out.println("Logo is displayed.");
	        } else {
	            System.out.println("Logo is NOT displayed.");
	        }
	    }

	    @Test(priority = 2)
	    public void navigateToAboutUs() throws InterruptedException {
	        WebElement whoWeAre = driver.findElement(By.xpath("//a[text()='Who we are']"));
	        whoWeAre.click();
	        
	        WebElement aboutUs = driver.findElement(By.xpath("//a[text()='About us']"));
	        aboutUs.click();


	        String actualTitle = driver.getTitle();
	        System.out.println("Page title: " + actualTitle);

	    }
	    
	    @Test(priority = 3)
	    public void scrollAndClickContact_UsingActions() {
	        WebElement contact = driver.findElement(By.xpath("//li[normalize-space(text())='Contact']"));

	        Actions act = new Actions(driver);
	        act.moveToElement(contact).click().perform();

	        System.out.println("Scrolled and clicked on Contact");
	    }




	    @Test(priority = 4)
	    public void fillContactForm() throws InterruptedException {
	 
	    	JavascriptExecutor js=(JavascriptExecutor)driver; //scrolldown using javascriptExecuter
	    	js.executeScript("window.scrollBy(0,400)","");
	    	
	    	driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li")).click();
	       
	        WebElement nameField = driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]"));
	        WebElement emailField = driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]"));
	        WebElement subjectField = driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]"));
	        WebElement messageField = driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea"));

	        nameField.sendKeys("Aiswarya");
	        emailField.sendKeys("aiswaryanr23@gmail.com");
	        subjectField.sendKeys("Test Automation");
	        messageField.sendKeys("abcd");

	        System.out.println("Contact form fields filled successfully.");


	        driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/button")).click();
	    }

}
