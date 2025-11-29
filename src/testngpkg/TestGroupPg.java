package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestGroupPg {
	 
	@BeforeTest
	public void setUp() {
		System.out.println("Browser opening");
	}
	
	@BeforeMethod
	public void urlLoading() {
		System.out.println("open url");
	}
	
	@Test(priority=2 ,invocationCount=3 )
	public void test1() {
		System.out.println("Test  1");
	}
	
	@Test(priority = 4 ,enabled=true)
	public void test2() {
		System.out.println("Test  2");
	}
	
	@Test(priority = 1,groups="smoke")
	public void test3() {
		System.out.println("Test  3");
	}
	
	@Test(priority=2, dependsOnMethods="test2" )
	public void test4() {
		System.out.println("Test 4 ");
	}
	
	@Test(groups = {"smoke","sanity"} )
	public void test5() {
		System.out.println("Test 5 ");
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("Test report");
	}
	@AfterTest
	public void tearDown() {
		System.out.println("Broswer closing");
	}
}
