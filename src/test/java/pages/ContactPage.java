package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {

    WebDriver driver;

    By contactMenu = By.linkText("Contact");
    
    By first_name = By.id("first_name");
    By last_name = By.id("last_name");
    
    By email = By.id("email");
    
    By subject = By.id("subject");
    By message = By.id("message");
    
    By attachment = By.id("attachment");
    
    By submitBtn = By.cssSelector("button[type='submit']");
    By successMsg = By.cssSelector(".alert-success");
    By errorMsgs = By.cssSelector(".invalid-feedback");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToContact() {
        driver.findElement(contactMenu).click();
    }

    public void submitEmptyForm() {
        driver.findElement(submitBtn).click();
    }

    public void fillForm(String userName, String userEmail, String userMessage, String userSubject, String userAttachment  ) {
        driver.findElement(first_name).sendKeys(userName);
        driver.findElement(last_name).sendKeys(userName);

        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(message).sendKeys(userMessage);
        
        driver.findElement(subject).sendKeys(userSubject);
        driver.findElement(message).sendKeys(userAttachment);
    }

    public boolean isSuccessMessageDisplayed() {
        return driver.findElement(successMsg).isDisplayed();
    }

    public int getErrorCount() {
        return driver.findElements(errorMsgs).size();
    }
}
