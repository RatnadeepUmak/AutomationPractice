package ratnadeepumak.testngpractice.pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;

	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}

//	@Test
//	public void testLogin() {
//		LoginPage pg = new LoginPage(driver);
//		pg.setUserName("Admin");
//		pg.setPassword("admin123");
//		pg.clickLogin();
//	}

	@Test
	public void testLogin2() {
		LoginPage2 pg1 = new LoginPage2(driver);
		pg1.setUserName("Admin");
		pg1.setPassword("admin123");
		pg1.clickLogin();
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
