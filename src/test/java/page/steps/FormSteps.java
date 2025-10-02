package page.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import page.method.FormMethod;
import page.object.FormObjects;

import java.util.List;
import java.util.Map;

public class FormSteps {

    public WebDriver driver;

    public FormSteps() {
        this.driver = Hooks.driver;
    }

    @Given("I open the form page {string}")
    public void i_open_the_form_page(String url) {
        FormMethod.Url(url, driver);
    }

    @When("I enter into the form fields")
    public void i_enter_into_the_form_fields(DataTable dataTable){
        List<Map<String, String>> formDataList = dataTable.asMaps(String.class, String.class);

        // Iterate through each map and fill the form
        for (Map<String, String> formData : formDataList) {
            // Call your FormMethods class (or the method to handle the form filling)
            FormMethod.fillFormData(driver, formData) ;
        }
    }

    @And("I press the submit button")
    public void i_press_the_submit_button() {
        FormMethod.clickOnFormSubmitButton(driver);
    }

    @Then("I should receive a confirmation that the form was submitted successfully")
    public void i_should_receive_a_confirmation_that_the_form_was_submitted_successfully() {

    }
}
