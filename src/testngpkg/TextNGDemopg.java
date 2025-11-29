package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TextNGDemopg {
	
	@BeforeTest
	public void setUp() {
		System.out.println("Browser opening");
	}
	
	@BeforeMethod
	public void urlLoading() {
		System.out.println("open url");
	}
	
	@Test
	public void test1() {
		System.out.println("Test  1");
	}
	
	@Test
	public void test2() {
		System.out.println("Test  2");
	}
	
	@Test
	public void test3() {
		System.out.println("Test  3");
	}
	
	@Test
	public void test4() {
		System.out.println("Test 4 ");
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
