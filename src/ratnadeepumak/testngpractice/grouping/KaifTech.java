package ratnadeepumak.testngpractice.grouping;

import org.testng.annotations.Test;

public class KaifTech {
	@Test (groups = "regression")
	public void signupByEmail() {
		System.out.println("Signup by Email....");
	}
	
	@Test (groups = "regression")
	public void signupByFaceBook() {
		System.out.println("Signup by facebook....");
	}
	
	@Test (groups = "regression")
	public void signupByTwitter() {
		System.out.println("Signup by twitter....");
	}
	
}
