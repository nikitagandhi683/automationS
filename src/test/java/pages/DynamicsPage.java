package pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicsPage {
	WebDriver driver;
    Actions actions;
    
    By dragSource = By.id("draggable");
    By dropTarget = By.id("droppable");
    By slider = By.xpath("//div[@id='slider-range']");
    By sliderMenu = By.xpath("//h2[normalize-space()='Slider']"); // Slider section link
    By tab2 = By.xpath("//a[text()='Tab 2']");
    By tabContent = By.id("tabs-2");
    By scrollDropdown = By.id("comboBox"); // Scrolling dropdown
    By dropdownItems = By.xpath("//div[contains(@class,'option')]");
    By dynamicButton = By.id("start");
    By hoverElement = By.xpath("//button[text()='Point Me']");
   
    public DynamicsPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    
}
    
    public void DragDrop() {
        WebElement source = driver.findElement(dragSource);
        WebElement target = driver.findElement(dropTarget);
        actions.dragAndDrop(source, target).perform();
    }
    
    public void navigateToSlider() {
        WebElement menu = driver.findElement(sliderMenu);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", menu);
        menu.click();
    }
    
    public void moveSlider() {
        WebElement sliderElement = driver.findElement(slider);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sliderElement);
        actions.clickAndHold(sliderElement)
                .moveByOffset(100, 0)
                .release()
                .perform();
    }
    
    public void WikipediaTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        
        By tabLocator = By.xpath("//h2[normalize-space()='Tabs']");
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(tabLocator));
        tab.click();

      
        By inputLocator = By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"); 
        WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(inputLocator));
        inputBox.sendKeys("TAB-11");
        inputBox.sendKeys(Keys.ENTER);

        System.out.println("TAB-11 selected and text entered successfully");
    }
    
    public void DynamicButton() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(By.className("start")))
                .click();
    }
    
    public void selectItemFromCustomDropdown(String itemName) {

        WebElement dropdown = driver.findElement(scrollDropdown);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown);
        
        dropdown.click(); // open dropdown

        List<WebElement> items = driver.findElements(dropdownItems);

        WebElement match = items.stream()
                .filter(i -> i.getText().equalsIgnoreCase(itemName))
                .findFirst()
                .orElse(null);

        Assert.assertNotNull("Item not found in dropdown: " + itemName, match);

        match.click();
    }
    public void hoverAndValidate() {
        actions.moveToElement(driver.findElement(hoverElement)).perform();
        Assert.assertTrue(driver.findElement(hoverElement).isDisplayed());
    }
    
    
    
}
