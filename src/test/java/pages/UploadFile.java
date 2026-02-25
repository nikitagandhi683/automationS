package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class UploadFile {

	
	WebDriver driver;
	
	By uploadInput = By.id("singleFileInput");
	
	public UploadFile(WebDriver driver){
		this.driver=driver;
		
	}
	
	public void uploadFile(String path) {
		
		String filePath = System.getProperty("user.dir") 
    	        + "\\src\\test\\resources\\samplefile.txt";
		driver.findElement(uploadInput).sendKeys(filePath);
		
		Assert.assertTrue(driver.findElement(uploadInput).isDisplayed());
	}
	
}
