package page.method;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import page.object.HomePageSideMenuObjects;

public class HomePageLeftMenuMethods {
    private static final Logger logger = LoggerFactory.getLogger(FormMethod.class);

    public static void Url(String URL, WebDriver driver) {
        driver.get(URL);
    }

    public static void clickOnDashBoard(WebDriver driver){
        driver.findElement(HomePageSideMenuObjects.dashboard).click();
    }

    public static void clickOnCheckbox(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.checkbox).click();
    }

    public static void clickOnRadioButton(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.radiobutton).click();
    }

    public static void clickOnDropdown(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.dropdown).click();
    }

    public static void clickOnForm(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.form).click();
    }

    public static void clickOnWebTable(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.webTable).click();
    }

    public static void clickOnIframe(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.iframe).click();
    }

    public static void clickOnShadowDom(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.shadowDom).click();
    }

    public static void clickOnDragAndDrop(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.dragAndDrop).click();
    }

    public static void clickOnNotification(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.notification).click();
    }

    public static void clickOnJavaScriptAlert(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.javaScriptAlert).click();
    }

    public static void clickOnFileUpload(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.fileUpload).click();
    }

    public static void clickOnFileDownload(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.fileDownload).click();
    }

    public static void clickOnWindowPopupModal(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.windowPopupModal).click();
    }

    public static void clickOnListBox(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.listBox).click();
    }

    public static void clickOnSlider(WebDriver driver) {
        driver.findElement(HomePageSideMenuObjects.slider).click();
    }
}
