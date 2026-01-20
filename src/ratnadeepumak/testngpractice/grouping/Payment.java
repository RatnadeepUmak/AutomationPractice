package ratnadeepumak.testngpractice.grouping;

import org.testng.annotations.Test;

public class Payment {
	@Test (groups = {"sanity", "regression"})
	public void paymentByRuppes() {
		System.out.println("Payment by ruppers");
	}
	
	@Test (groups = {"sanity", "regression"})
	public void paymentByDoller() {
		System.out.println("Payment by doller");
	}
}
