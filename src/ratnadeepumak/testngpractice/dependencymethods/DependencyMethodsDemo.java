package ratnadeepumak.testngpractice.dependencymethods;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DependencyMethodsDemo {

		@Test (priority = 1)
		public void setup() {
			Assert.assertTrue(true);
		}
		
		@Test (priority = 2,dependsOnMethods = "setup")
		public void loginSetup() {
			Assert.assertTrue(false);
		}
		
		@Test (priority = 3, dependsOnMethods = "loginSetup")
		public void searchSetup() {
			Assert.assertTrue(true);
		}
		
		@Test (priority = 2, dependsOnMethods = "searchSetup")
		public void logoutSetup() {
			Assert.assertTrue(true);
		}

}
