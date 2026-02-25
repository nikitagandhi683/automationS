package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;


import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources",
    glue = {"stepDef", "hooks"},
    plugin = {"pretty",
    		"html:target/cucumber-reports/HtmlReport.html",
    		"json:target/cucumber-reports/Cucumber.json",
    		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class TestRunner {
}
//allure report
//search for extent report