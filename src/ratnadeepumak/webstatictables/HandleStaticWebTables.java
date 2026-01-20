package ratnadeepumak.webstatictables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleStaticWebTables {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)Find the total number of rows in the table
		int totalTableRows = driver.findElements(By.cssSelector("table[name='BookTable'] tr")).size();
		System.out.println("Number of Rows in Table : "+totalTableRows);
		
		//2)Find the total number of columns in the table
	    int totalTableColumn = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
	    System.out.println("Number of Column in Table : "+totalTableColumn);

	    
	    //3)Read data from specific row and column (ex: 5th row and 1st column)
	    String specificValue = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
	    System.out.println("Extracted specific value from table is : "+specificValue);
	    
	    //4)Read all the data from rows and columns
	    for(int row = 2; row <= totalTableRows; row++) {
	    	for(int column = 1; column <= totalTableColumn; column++) {
	    		String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td["+column+"]")).getText();
	    		System.out.print(value+"\t");
	    	}
	    	System.out.println();
	    }
	    
	    //5) print book name whose author is mukesh
	    for(int row = 2; row <= totalTableRows; row++) {
	    	String authorName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[2]")).getText();
	    	if(authorName.equalsIgnoreCase("Mukesh")) {
	    		String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText();
	    		System.out.println("Book Name is : "+bookName);
	    	}
	    }
	    
	    //5) capture all the price and print total price
	    int totalPrice = 0;
	    for(int row = 2; row <= totalTableRows; row++) {
	    	String prices = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[4]")).getText();
	    	totalPrice = totalPrice + Integer.parseInt(prices);
	    }
	    System.out.println("Total price of all books is : "+totalPrice);
	}

}
