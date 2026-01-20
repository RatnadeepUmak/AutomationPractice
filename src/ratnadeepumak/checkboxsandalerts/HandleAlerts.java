package ratnadeepumak.checkboxsandalerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)Normal alert with ok button
		driver.findElement(By.id("alertBtn")).click();
//		Alert myAlert = driver.switchTo().alert();
//		System.out.println(myAlert.getText());
//		myAlert.accept();
		
		
		//2)Confirmation alert - Ok and Cancel
//		driver.findElement(By.id("confirmBtn")).click();
//		driver.switchTo().alert().dismiss();
		
		
		//3)Promt alert - Input box
//		driver.findElement(By.id("promptBtn")).click();
//		Alert myAlert = driver.switchTo().alert();
//		myAlert.sendKeys("Welcome Ashu");
//		myAlert.accept();
		
		//4) Without using switchTo() accept alert
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert myAlert = myWait.until(ExpectedConditions.alertIsPresent());
		System.out.println(myAlert.getText());
		myAlert.accept();
	}

}
