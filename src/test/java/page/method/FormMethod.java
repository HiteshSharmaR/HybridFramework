package page.method;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import page.object.FormObjects;

import java.util.Map;

public class FormMethod {
    private static final Logger logger = LoggerFactory.getLogger(FormMethod.class);
   public static void Url(String URL, WebDriver driver){
        driver.get(URL);
   }

   public static void fillFormData (WebDriver driver, Map<String, String> formdata){
       logger.info("Filling form with data: {}", formdata);
       driver.findElement(FormObjects.firstNameField).sendKeys(formdata.get("firstName"));
       driver.findElement(FormObjects.middleName).sendKeys(formdata.get("middleName"));
       driver.findElement(FormObjects.lastName).sendKeys(formdata.get("lastName"));
       driver.findElement(FormObjects.email).sendKeys(formdata.get("email"));
       driver.findElement(FormObjects.password).sendKeys(formdata.get("password"));
       driver.findElement(FormObjects.address).sendKeys(formdata.get("address"));
       driver.findElement(FormObjects.city).sendKeys(formdata.get("city"));
       driver.findElement(FormObjects.state).sendKeys(formdata.get("state"));
       driver.findElement(FormObjects.pinCode).sendKeys(formdata.get("pinCode"));
       logger.info("Form filled successfully.");
   }

   public static void clickOnFormSubmitButton (WebDriver driver){
       // Implementation for clicking the submit button
       driver.findElement(FormObjects.submitButton).click();
   }
}
