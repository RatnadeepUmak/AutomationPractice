package ratnadeepumak.dynamicpaginationtable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDynamicTablePagination {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']//li"));
		System.out.println(pages.size());
		
		
	    List<WebElement> tableColumns = driver.findElements(By.xpath("//table[@id='productTable']//th"));
	    
	    for(int p = 1; p <= pages.size(); p++) {
	    	WebElement active_Page = driver.findElement(By.xpath("//ul[@class=\"pagination\"]//*[text()="+p+"]"));
	    	active_Page.click();
	    
	    List<WebElement> tableRows = driver.findElements(By.xpath("//table[@id='productTable']//tr"));
	    for(int row = 1; row < tableRows.size(); row++) {
	    	String productName = driver.findElement(By.xpath("//table[@id='productTable']//tr["+row+"]//td[2]")).getText();
	    	String price = driver.findElement(By.xpath("//table[@id='productTable']//tr["+row+"]//td[3]")).getText();
	    	WebElement selectBox = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+row+"]//td[4]//input"));
	    	 if (!selectBox.isSelected()) {
	    		 selectBox.click();
	         }
	    	System.out.println(productName+" "+price);
	    }
	    }
	}

}
