package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    By product = By.linkText("Combination Pliers");
    By addToCartBtn = By.id("btn-add-to-cart");
    By cartIcon = By.id("cart");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openProduct() {
        driver.findElement(product).click();
    }

    public void addToCart() {
        driver.findElement(addToCartBtn).click();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}
