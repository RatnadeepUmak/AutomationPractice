package ratnadeepumak.testngpractice.annotations;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {
	@BeforeSuite
	public void loginPoint() {
		System.out.println("Application going to login BeforeSuite...");
	}
	
	@Test (priority = 1)
	public void searchPoint() {
		System.out.println("Application going to Search...");
	}
	
	@Test (priority = 2)
	public void advSearch() {
		System.out.println("Application going to Advance Search...");
	}
	
	@AfterSuite
	public void logoutPoint() {
		System.out.println("Application going to Logout AfterSuite...");
	}
}
