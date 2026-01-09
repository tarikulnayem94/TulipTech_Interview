package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    By quantityInput = By.id("quantity-01kehe83ydh89y1d5qygptyjr5");
    By totalPrice = By.cssSelector(".total");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void updateQuantity(String qty) {
        quantityInput(driver).clear();
        quantityInput(driver).sendKeys(qty);
    }

    private org.openqa.selenium.WebElement quantityInput(WebDriver driver) {
        return driver.findElement(quantityInput);
    }

    public String getTotalPrice() {
        return driver.findElement(totalPrice).getText();
    }
}
