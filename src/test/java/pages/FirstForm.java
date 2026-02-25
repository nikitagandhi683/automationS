package pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FirstForm {

    WebDriver driver;
    WebDriverWait wait;

    public FirstForm(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    By formTitle = By.xpath("//h2[text()='Automation Practice Form']");
    By name = By.id("name");
    By email = By.id("email");
    By phone = By.id("phone");
    By address = By.id("textarea");
    By femaleRadio = By.id("female");
    By daysCheckboxes = By.xpath("//input[@type='checkbox']");
    By countryDropdown = By.id("country");
    By datePicker1 = By.id("datepicker");  // simple date
    By datePicker2 = By.id("txtDate");     // advanced date
    By startDate = By.cssSelector("#start-date");
    By submitBtn = By.xpath("//button[text()='Submit']");
    By colorsListBox = By.id("colors");    // scrolling dropdown
    By paragraphBox = By.id("textarea");
    By paragraphSubmit = By.xpath("//button[text()='Submit']");
    
    
   public boolean verify_form_visible(){
	   
	   By formHeading = By.xpath("//h1[normalize-space()='Automation Testing Practice']");
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(formHeading));
		 return element.isDisplayed();
    }
   
   public void enter_required_details() {
	   driver.findElement(name).clear();
       driver.findElement(name).sendKeys("Taniya");
       driver.findElement(email).clear();
       driver.findElement(email).sendKeys("tani@gmail.com");
       driver.findElement(phone).clear();
       driver.findElement(phone).sendKeys("1136543210");
       driver.findElement(address).clear();
       driver.findElement(address).sendKeys("Amravati, Maharashtra");
   }
// parameterize for both t and T 
   //search for this logic
   public void select_gender_and_Days(String letter) {

	   
	    WebElement female = driver.findElement(femaleRadio);
	    female.click();
	    Assert.assertTrue(female.isSelected());

	    
	    List<WebElement> days = driver.findElements(daysCheckboxes);
	    // thiss is for each loop
	    for (WebElement day : days) {
	        if (day.getText().toLowerCase().contains(letter.toLowerCase())) {
	            day.click();
	           
	            
	            //another way if we want to run twice with different letters
//	            List<WebElement> days = driver.findElements(daysCheckboxes);
//
//	            for (WebElement day : days) {
//
//	                String dayText = day.getText().toLowerCase();
//
//	                if (dayText.contains(letter.toLowerCase()) && !day.isSelected()) {
//	                    day.click();
//	                }
//	            }
	        }
	    }
	    
	}


//
//	public void select_country() {
//		// TODO Auto-generated method stub
//		Select country1 = new Select(driver.findElement(countryDropdown));
//		country1.getFirstSelectedOption();
//	}
//   
   
   public void select_country() {
	    Select country1 = new Select(driver.findElement(countryDropdown));
	    country1.selectByVisibleText("United States");
	}

   
//   public void select_colours() {
//	   List<WebElement> colours = driver.findElements(colorsListBox);
//	   for(WebElement colour : colours) {
//		   if(colour.getText().toLowerCase().contains("green")) {
//			   colour.click();
//		   }
//	   }
//   }
   
   public void select_colours() {
	    Select colors = new Select(driver.findElement(colorsListBox));
	    colors.selectByVisibleText("Blue");
	}

	   
	public void select_date(String date) {
		   
		WebElement dateField = driver.findElement(datePicker1);
        dateField.clear();
        dateField.sendKeys(date);
        Assert.assertEquals(date, dateField.getAttribute("value"));
	   
   }

	public void selectAdvDate(String month, String year, String day) {
        WebElement dateInput = driver.findElement(datePicker2);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dateInput);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-datepicker-title")));

        while (true) {
            String displayedMonth = driver.findElement(By.className("ui-datepicker-month")).getText().trim();
            String displayedYear = driver.findElement(By.className("ui-datepicker-year")).getText().trim();

            if (displayedMonth.equalsIgnoreCase(month) && displayedYear.equals(year)) {
                break;
            }

            driver.findElement(By.xpath("//a[@data-handler='next']")).click();
        }

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"));
        for (WebElement d : allDates) {
            if (d.getText().equals(day)) {
                d.click();
                break;
            }
        }
    }


	public void submitForm() {
        driver.findElement(submitBtn).click();
    }
}


