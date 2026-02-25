package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	public static WebDriver driver;

    public static void initialize() {
        
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    public static void tearDown() {
        driver.quit();
    }
}
