package api;

import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductApiTest {

    @Test
    public void verifyProductsApi() {
        RestAssured.baseURI = "https://practicesoftwaretesting.com/api";

        int statusCode =
                RestAssured
                        .given()
                        .when()
                        .get("/products")
                        .then()
                        .extract()
                        .statusCode();

        Assert.assertEquals(statusCode, 200);
    }
}
