package tests;

import base.BaseTest;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactPage;

public class ContactFormTest extends BaseTest {
	
	protected WebDriver driver;

    @Test
    public void verifyContactFormValidationAndSubmission() {
        ContactPage contact = new ContactPage(driver);

        contact.navigateToContact();
        contact.submitEmptyForm();

        Assert.assertTrue(contact.getErrorCount() > 0,
                "Validation errors should be displayed");

        contact.fillForm("Tarikul", "Nayem", "tarikul.ewu@gmail.com", "customer service", "test message");
        contact.submitEmptyForm();

        Assert.assertTrue(contact.isSuccessMessageDisplayed(),
                "Success message should be displayed");
    }
}
