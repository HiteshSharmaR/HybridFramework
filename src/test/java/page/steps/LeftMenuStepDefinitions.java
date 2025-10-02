package page.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import page.method.HomePageLeftMenuMethods;
import page.object.HomePageSideMenuObjects;

public class LeftMenuStepDefinitions {

    public WebDriver driver;

    public LeftMenuStepDefinitions() {
        this.driver = Hooks.driver;
    }

    @Given("I navigate to the homepage {string}")
    public void iNavigateToTheHomepage(String url) {
        HomePageLeftMenuMethods.Url(url, driver);
    }

    @When("I click on all available menus options")
    public void iClickOnAllAvailableMenusOptions() {
        HomePageLeftMenuMethods.clickOnDashBoard(driver);
        HomePageLeftMenuMethods.clickOnCheckbox(driver);
        HomePageLeftMenuMethods.clickOnRadioButton(driver);
        HomePageLeftMenuMethods.clickOnDropdown(driver);
        HomePageLeftMenuMethods.clickOnForm(driver);
        HomePageLeftMenuMethods.clickOnWebTable(driver);
        HomePageLeftMenuMethods.clickOnIframe(driver);
        HomePageLeftMenuMethods.clickOnShadowDom(driver);
        HomePageLeftMenuMethods.clickOnDragAndDrop(driver);
        HomePageLeftMenuMethods.clickOnNotification(driver);
        HomePageLeftMenuMethods.clickOnJavaScriptAlert(driver);
        HomePageLeftMenuMethods.clickOnFileUpload(driver);
        HomePageLeftMenuMethods.clickOnFileDownload(driver);
        HomePageLeftMenuMethods.clickOnWindowPopupModal(driver);
        HomePageLeftMenuMethods.clickOnListBox(driver);
        HomePageLeftMenuMethods.clickOnSlider(driver);
    }

    @Then("All page should be opened properly")
    public void allPageShouldBeOpenedProperly() {
    }
}