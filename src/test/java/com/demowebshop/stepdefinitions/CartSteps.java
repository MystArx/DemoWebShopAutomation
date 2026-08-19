package com.demowebshop.stepdefinitions;

import org.testng.Assert;

import com.demowebshop.base.BaseTest;
import com.demowebshop.pages.CartPage;
import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.ProductPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;

    private String productName = "14.1-inch Laptop";

    @Given("the user is on the Demo Web Shop")
    public void the_user_is_on_the_demo_web_shop() {

        String expectedUrl =
                "https://demowebshop.tricentis.com/";

        String actualUrl =
                BaseTest.driver.getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl);

        homePage = new HomePage(BaseTest.driver);
        productPage = new ProductPage(BaseTest.driver);
        cartPage = new CartPage(BaseTest.driver);
    }

    @When("the user adds a product to the shopping cart")
    public void the_user_adds_a_product_to_the_shopping_cart() {

        homePage.selectProduct(productName);

        productPage.addToCart();
    }

    @When("the user opens the shopping cart")
    public void the_user_opens_the_shopping_cart() {

        cartPage.openCart();
    }

    @Then("the product should be displayed in the shopping cart")
    public void the_product_should_be_displayed_in_the_shopping_cart() {

        Assert.assertTrue(
                cartPage.isProductDisplayed(productName),
                "Product was not found in shopping cart: " + productName
        );
    }
}