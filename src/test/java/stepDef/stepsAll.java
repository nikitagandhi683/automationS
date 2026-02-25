package stepDef;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.AlertsPage;
import pages.DynamicsPage;
import pages.FirstForm;
import pages.LinkPage;
import pages.TablesPage;
import pages.UploadFile;

public class stepsAll {

	FirstForm firstForm;
	AlertsPage alertsPage;
	DynamicsPage dynamicsPage;
	UploadFile uploadFile;
	TablesPage tablesPage;
	LinkPage linkPage;

	@Given("user launches website")
	public void user_launches_application() {
		Hooks.driver.get("https://testautomationpractice.blogspot.com/");
		
		new WebDriverWait(Hooks.driver, Duration.ofSeconds(15))
		.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		
		firstForm = new FirstForm(Hooks.driver);
		alertsPage = new AlertsPage(Hooks.driver);
		dynamicsPage = new DynamicsPage(Hooks.driver);
		uploadFile = new UploadFile(Hooks.driver);
		tablesPage = new TablesPage(Hooks.driver);
		linkPage = new LinkPage(Hooks.driver);
	}

	@Then("verify form is visible")
	public void verifyFormVisible() {
		firstForm.verify_form_visible();
	}
	
	@Then("enter required details")
	public void enterRequiredDetails() {
		firstForm.enter_required_details();
	}
	@Then("user selects gender and days containing {string}")
	public void user_selects_gender_and_days_containing(String letter) {
	    firstForm.select_gender_and_Days(letter);
	}

	
	@And("user select country \"United States\"")
	public void user_select_country() {
		firstForm.select_country();
	}
	@And("user select colours")
	public void user_select_colours() {
		firstForm.select_colours();
	}
	
	@And("user select date {string}")
	public void user_select_date(String date) {
		firstForm.select_date(date);
	}
	
	
	
	@And("user select advance date {string} {string} {string}")
	public void user_select_adv_date(String month, String year, String day) {
	    firstForm.selectAdvDate(month, year, day);
	}

	@And("user submits the form")
	public void user_submits_the_form() {
	    firstForm.submitForm();
	}
	
	@Then("user verify simple alert")
	public void user_verify_simple_alert() {
	    alertsPage.simpleAlert();
	}
	@And("user verify confirmation alert with accept")
	public void user_verify_confirmation_alert_with_accept() {
	    alertsPage.confirmationAlert(true);
	}
	@And("user verify confirmation alert with dismiss")
	public void user_verify_confirmation_alert_with_dismiss() {
	   alertsPage.confirmationAlert(false);
	}
	@And("user verify prompt alert with text {string}")
	public void user_verify_prompt_alert_with_text(String string) {
		alertsPage.PromptAlert(string);
	}
	@And("user verify delayed alert")
	public void user_verify_delayed_alert() {
		alertsPage.DelayedAlerts();
	}
	@Then("user performs drag and drop")
	public void user_performs_drag_and_drop() {
		dynamicsPage.DragDrop();
	}
	
	@Then("user drags the silder")
	public void user_drags_the_silder() {
		dynamicsPage.navigateToSlider();		
		dynamicsPage.moveSlider();
	}
	
	@Then("user check wikepedia tab")
	public void user_check_wikepedia_tab() {
		dynamicsPage.WikipediaTab();
	}
	@Then("user clicks dynamic button once enabled")
	public void user_clicks_dynamic_button_once_enabled() {
		dynamicsPage.DynamicButton();
	}
	@Then("user selects dropdown element {string} from custom dropdown")
	public void user_selects_dropdown_element_from_custom_dropdown(String string) {
		dynamicsPage.selectItemFromCustomDropdown(string);
	}
	
	 @Then("user uploads file {string}")
	    public void user_uploads_file(String path) {
	        uploadFile.uploadFile(path);
	    }

	 @Then("user validates all links are working")
	    public void user_validates_links() throws Exception {
	        linkPage.validateLinks();
	    }
}
