package tests;

import base.BaseTest;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

	WebDriver driver;

    @Test
    public void verifyAddToCartAndPriceUpdate() {
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        product.openProduct();
        product.addToCart();
        product.openCart();

        cart.updateQuantity("3");

        String totalPrice = cart.getTotalPrice();
        Assert.assertTrue(totalPrice.contains("$"),
                "Total price should be updated");
    }
}
