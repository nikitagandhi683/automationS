package pages;

import java.net.HttpURLConnection;
import java.net.URL;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LinkPage {
	WebDriver driver;

    public LinkPage(WebDriver driver) {
        this.driver = driver;
    }
    public void validateLinks() throws Exception {
        for (WebElement link : driver.findElements(By.tagName("a"))) {

            String url = link.getAttribute("href");
            if (url == null || url.isEmpty()) continue;

            int code = ((HttpURLConnection) new URL(url).openConnection()).getResponseCode();

            Assert.assertTrue("Broken link: " + url + " → " + code, code < 400);
        }
    }
    
}
