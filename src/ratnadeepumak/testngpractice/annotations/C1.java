package ratnadeepumak.testngpractice.annotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class C1 {
	
	@BeforeMethod
	public void loginPoint() {
		System.out.println("Application going to login BeforeMethod...");
	}
	
	@Test (priority = 1)
	public void searchPoint() {
		System.out.println("Application going to Search...");
	}
	
	@Test (priority = 2)
	public void advSearch() {
		System.out.println("Application going to Advance Search...");
	}
	
	@AfterMethod
	public void logoutPoint() {
		System.out.println("Application going to Logout AfterMethod...");
	}
}
