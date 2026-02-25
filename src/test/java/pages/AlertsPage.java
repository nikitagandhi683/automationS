package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage {

	 WebDriver driver;
	    WebDriverWait wait;
	
	    
	    By simpleAlert = By.id("alertBtn");
	    By confirmBtn = By.id("confirmBtn");
	    By promptBtn = By.id("promptBtn");
	    
	    public AlertsPage(WebDriver driver) {
	    	this.driver=driver;
	    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	    
	    public void simpleAlert() {
	    	driver.findElement(simpleAlert).click();
	    	driver.switchTo().alert().accept();
	    }
	    
	    public void confirmationAlert(boolean accept) {
	    	driver.findElement(confirmBtn).click();
	    	Alert alert =  driver.switchTo().alert();
	    	if (accept) alert.accept();
	        else alert.dismiss();
	    }
	    
	    public void PromptAlert(String text) {
	    	driver.findElement(promptBtn).click();
	    	Alert alert =  driver.switchTo().alert();
	    	alert.sendKeys(text);
	    	alert.accept();
	    }
	    
	    public void DelayedAlerts() {
	        driver.findElement(simpleAlert).click();
	        wait.until(ExpectedConditions.alertIsPresent());
	        driver.switchTo().alert().accept();
	    }
}
