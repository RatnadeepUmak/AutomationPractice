package ratnadeepumak.testngpractice.annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C2 {
	@BeforeTest
	public void loginPoint() {
		System.out.println("Application going to login BeforeClass...");
	}
	
	@Test (priority = 1)
	public void searchPoint() {
		System.out.println("Application going to Search...");
	}
	
	@Test (priority = 2)
	public void advSearch() {
		System.out.println("Application going to Advance Search...");
	}
	
	@AfterTest
	public void logoutPoint() {
		System.out.println("Application going to Logout AfterClass...");
	}
}
