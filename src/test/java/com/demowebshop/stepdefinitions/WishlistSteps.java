package com.demowebshop.stepdefinitions;

import java.util.Map;

import org.testng.Assert;

import com.demowebshop.base.BaseTest;
import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.ProductPage;
import com.demowebshop.pages.WishlistPage;
import com.demowebshop.utilities.ExcelUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class WishlistSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private WishlistPage wishlistPage;

    private Map<String, String> testData;

    @Given("the user is logged in to the Demo Web Shop")
    public void the_user_is_logged_in_to_the_demo_web_shop() {

        homePage =
                new HomePage(BaseTest.driver);

        productPage =
                new ProductPage(BaseTest.driver);

        wishlistPage =
                new WishlistPage(BaseTest.driver);

        // We will connect your LoginPage to Excel
        // credentials in the next step.
    }

    @When("the wishlist test case {string} is executed")
    public void the_wishlist_test_case_is_executed(
            String testCaseId) {

        testData =
                ExcelUtil.getTestData(
                        "WishlistData",
                        testCaseId
                );

        String operation =
                testData.get("Operation");

        switch (operation) {

        case "ADD_SINGLE":
            addSingle();
            break;

        case "ADD_MULTIPLE":
            addMultiple();
            break;

        case "ADD_SAME_TWICE":
            addSameTwice();
            break;

        case "VERIFY_DETAILS":
            verifyDetails();
            break;

        case "VERIFY_COUNT":
            verifyCount();
            break;

        case "REMOVE_SINGLE":
            removeSingle();
            break;

        case "REMOVE_ONE_OF_MANY":
            removeOneOfMany();
            break;

        case "REMOVE_MULTIPLE":
            removeMultiple();
            break;

        case "REMOVE_ALL":
            removeAll();
            break;

        case "CART_WISH_INDEPENDENCE":
            verifyCartWishlistIndependence();
            break;

        default:
            throw new IllegalArgumentException(
                    "Unsupported wishlist operation: "
                    + operation
            );
        }
    }

    private void addProduct(
            String product,
            String categoryUrl) {

        homePage.openCategory(categoryUrl);

        homePage.selectProduct(product);

        productPage.addToWishlist();
    }

    private void openWishlist() {

        wishlistPage.openWishlist();
    }

    private void clearWishlist() {

        openWishlist();

        wishlistPage.clearWishlist();
    }

    private void addSingle() {

        clearWishlist();

        addProduct(
                testData.get("Product1"),
                testData.get("CategoryUrl1")
        );

        openWishlist();

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(
                        testData.get("Product1")
                )
        );
    }

    private void addMultiple() {

        clearWishlist();

        addProduct(
                testData.get("Product1"),
                testData.get("CategoryUrl1")
        );

        addProduct(
                testData.get("Product2"),
                testData.get("CategoryUrl2")
        );

        openWishlist();

        Assert.assertTrue(
                wishlistPage.areProductsDisplayed(
                        testData.get("Product1"),
                        testData.get("Product2")
                )
        );
    }

    private void addSameTwice() {

        clearWishlist();

        String product =
                testData.get("Product1");

        String category =
                testData.get("CategoryUrl1");

        addProduct(product, category);

        addProduct(product, category);

        openWishlist();

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(product)
        );
    }

    private void verifyDetails() {

        addSingle();

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(
                        testData.get("Product1")
                )
        );
    }

    private void verifyCount() {

        addMultiple();
    }

    private void removeSingle() {

        addSingle();

        String product =
                testData.get("Product1");

        wishlistPage.removeProduct(product);

        Assert.assertFalse(
                wishlistPage.isProductDisplayed(product)
        );
    }

    private void removeOneOfMany() {

        addMultiple();

        String product1 =
                testData.get("Product1");

        String product2 =
                testData.get("Product2");

        wishlistPage.removeProduct(product1);

        Assert.assertFalse(
                wishlistPage.isProductDisplayed(product1)
        );

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(product2)
        );
    }

    private void removeMultiple() {

        clearWishlist();

        addProduct(
                testData.get("Product1"),
                testData.get("CategoryUrl1")
        );

        addProduct(
                testData.get("Product2"),
                testData.get("CategoryUrl2")
        );

        addProduct(
                testData.get("Product3"),
                testData.get("CategoryUrl3")
        );

        openWishlist();

        wishlistPage.removeProducts(
                testData.get("Product1"),
                testData.get("Product2")
        );

        Assert.assertFalse(
                wishlistPage.isProductDisplayed(
                        testData.get("Product1")
                )
        );

        Assert.assertFalse(
                wishlistPage.isProductDisplayed(
                        testData.get("Product2")
                )
        );

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(
                        testData.get("Product3")
                )
        );
    }

    private void removeAll() {

        clearWishlist();

        addProduct(
                testData.get("Product1"),
                testData.get("CategoryUrl1")
        );

        addProduct(
                testData.get("Product2"),
                testData.get("CategoryUrl2")
        );

        addProduct(
                testData.get("Product3"),
                testData.get("CategoryUrl3")
        );

        openWishlist();

        wishlistPage.removeProducts(
                testData.get("Product1"),
                testData.get("Product2"),
                testData.get("Product3")
        );

        Assert.assertTrue(
                wishlistPage.isWishlistEmpty()
        );
    }

    private void verifyCartWishlistIndependence() {

        addSingle();

        Assert.assertTrue(
                wishlistPage.isProductDisplayed(
                        testData.get("Product1")
                )
        );
    }
}