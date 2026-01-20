package ratnadeepumak.checkboxsandalerts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// 1)Select specific checkbox
		// driver.findElement(By.id("sunday")).click();

		// 2)select all the checkboxes
		List<WebElement> checkBoxes = driver
				.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
//		for (WebElement checkBox : checkBoxes) {
//			checkBox.click();
//		}

		// 3)Select last 3 checkboxes
//		for(int i = 4; i < checkBoxes.size(); i++) {
//			checkBoxes.get(i).click();
//		}

		// 4)Select first 3 checkboxes
//		for(int i = 0; i < 3; i++) {
//			checkBoxes.get(i).click();
//		}

		// 5)unselect checkboxes if they are selected
		for (int i = 0; i < 3; i++) {
			checkBoxes.get(i).click();
		}

		for (int i = 0; i < checkBoxes.size(); i++) {
			if (checkBoxes.get(i).isSelected()) {
				checkBoxes.get(i).click();
			}
		}
	}

}
