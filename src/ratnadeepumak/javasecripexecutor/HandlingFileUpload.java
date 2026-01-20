package ratnadeepumak.javasecripexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("filesToUpload")).sendKeys(System.getProperty("user.dir")+"\\Text1.txt");
		
		String uploadedFile = driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText();
		
		if(uploadedFile.equalsIgnoreCase("Text1.txt")) {
			System.out.println("Test is Passed");
		}else {
			System.out.println("Test is Failed");
		}

	}

}
