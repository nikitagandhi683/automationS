package pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TablesPage {
	WebDriver driver;
	
	By tableRows = By.xpath("//table[@name='BookTable']/tbody/tr");

	  public TablesPage(WebDriver driver) {
	        this.driver = driver;
	    }
	  
	  public void TableRowCount(int expected) {
	        List<WebElement> rows = driver.findElements(tableRows);
	        Assert.assertEquals(rows.size(), expected);
	    }
}
