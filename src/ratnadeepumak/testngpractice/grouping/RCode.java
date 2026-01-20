package ratnadeepumak.testngpractice.grouping;

import org.testng.annotations.Test;

public class RCode {
	@Test (groups = "sanity")
	public void loginByEmail() {
		System.out.println("Application login by email....");
	}
	
	@Test (groups = "sanity")
	public void loginByFacebook() {
		System.out.println("Application login by facebook....");
	}
	
	@Test (groups = "sanity")
	public void loginByTwitter() {
		System.out.println("Application login by twitter....");
	}
}
