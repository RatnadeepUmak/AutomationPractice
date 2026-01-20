package ratnadeepumak.testngpractice;

import org.testng.annotations.Test;

public class FirstTestngDemo {
	
	@Test (priority = 1)
	public void openApp() {
		System.out.println("Application is opning");
	}
	
	@Test (priority = 2)
	public void appLogin() {
		System.out.println("Application is Login");
	}
	
	@Test (priority = 3)
	public void appLogout() {
		System.out.println("Application is Logout");
	}
}
