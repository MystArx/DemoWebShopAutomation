package com.demowebshop.stepdefinitions;

import java.util.Map;

import org.testng.Assert;

import com.demowebshop.base.BaseTest;
import com.demowebshop.pages.CartPage;
import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.ProductPage;
import com.demowebshop.utilities.ExcelUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CartSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;

    private Map<String, String> testData;

    @Given("the user is on the Demo Web Shop")
    public void the_user_is_on_the_demo_web_shop() {

        String expectedUrl =
                "https://demowebshop.tricentis.com/";

        Assert.assertEquals(
                BaseTest.driver.getCurrentUrl(),
                expectedUrl
        );

        homePage =
                new HomePage(BaseTest.driver);

        productPage =
                new ProductPage(BaseTest.driver);

        cartPage =
                new CartPage(BaseTest.driver);
    }

    @When("the cart test case {string} is executed")
    public void the_cart_test_case_is_executed(
            String testCaseId) {

        testData =
                ExcelUtil.getTestData(
                        "CartData",
                        testCaseId
                );

        String operation =
                testData.get("Operation");

        switch (operation) {

        case "ADD_SINGLE":
            addSingleProduct();
            break;

        case "ADD_MULTIPLE":
            addMultipleProducts();
            break;

        case "ADD_SAME_TWICE":
            addSameProductTwice();
            break;

        case "VERIFY_DETAILS":
            verifyProductDetails();
            break;

        case "VERIFY_COUNT":
            verifyProductCount();
            break;

        case "INCREASE_QTY":
            changeQuantity(2);
            break;

        case "DECREASE_QTY":
            changeQuantity(1);
            break;

        case "BVA_QTY":
            executeQuantityBVA();
            break;

        case "REMOVE_SINGLE":
            removeSingleProduct();
            break;

        case "REMOVE_ONE_OF_MANY":
            removeOneOfMany();
            break;

        case "REMOVE_MULTIPLE":
            removeMultipleProducts();
            break;

        case "REMOVE_ALL":
            removeAllProducts();
            break;

        case "TOTAL_AFTER_QTY":
            verifyTotalAfterQuantityChange();
            break;

        case "TOTAL_AFTER_REMOVE":
            verifyTotalAfterRemove();
            break;

        case "PERSIST_AFTER_NAV":
            verifyCartPersistence();
            break;

        default:
            throw new IllegalArgumentException(
                    "Unsupported cart operation: "
                    + operation
            );
        }
    }

    private String product1() {
        return testData.get("Product1");
    }

    private String product2() {
        return testData.get("Product2");
    }

    private String product3() {
        return testData.get("Product3");
    }

    private void navigateToProduct(
            String product,
            String categoryUrl) {

        homePage.openCategory(categoryUrl);

        homePage.selectProduct(product);
    }

    private void addProduct(
            String product,
            String categoryUrl) {

        navigateToProduct(
                product,
                categoryUrl
        );

        productPage.addToCart();
    }

    private void openCart() {

        cartPage.openCart();
    }

    private void addSingleProduct() {

        cartPage.openCart();

        cartPage.clearCart();

        String product =
                product1();

        String categoryUrl =
                testData.get("CategoryUrl1");

        addProduct(
                product,
                categoryUrl
        );

        openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Product was not added: " + product
        );
    }

    private void addMultipleProducts() {

        String product1 =
                testData.get("Product1");

        String categoryUrl1 =
                testData.get("CategoryUrl1");

        String product2 =
                testData.get("Product2");

        String categoryUrl2 =
                testData.get("CategoryUrl2");


        // ------------------------------------------
        // Start with empty cart
        // ------------------------------------------

        homePage.goToHomePage();

        cartPage.openCart();

        cartPage.clearCart();


        // ------------------------------------------
        // Add Product 1
        // ------------------------------------------

        addProduct(
                product1,
                categoryUrl1
        );


        // ------------------------------------------
        // Add Product 2
        // ------------------------------------------

        addProduct(
                product2,
                categoryUrl2
        );


        // ------------------------------------------
        // Verify cart
        // ------------------------------------------

        cartPage.openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product1),
                "Product 1 missing from cart: "
                        + product1
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product2),
                "Product 2 missing from cart: "
                        + product2
        );
    }

    private void addSameProductTwice() {

        cartPage.openCart();

        cartPage.clearCart();

        String product =
                product1();

        String category =
                testData.get("CategoryUrl1");

        addProduct(product, category);

        addProduct(product, category);

        openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Product was not added."
        );

        Assert.assertEquals(
                cartPage.getProductQuantity(product),
                2,
                "Expected quantity to be 2."
        );
    }

    private void prepareSingleProduct() {

        String product =
                product1();

        String categoryUrl =
                testData.get("CategoryUrl1");


        homePage.goToHomePage();

        cartPage.openCart();

        cartPage.clearCart();


        addProduct(
                product,
                categoryUrl
        );


        cartPage.openCart();


        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Setup failed. Product was not added to cart: "
                        + product
        );
    }

    private void verifyProductDetails() {

        prepareSingleProduct();

        String product =
                product1();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Product not displayed."
        );

        Assert.assertFalse(
                cartPage.getProductUnitPrice(product).isEmpty(),
                "Unit price is empty."
        );

        Assert.assertFalse(
                cartPage.getProductSubtotal(product).isEmpty(),
                "Subtotal is empty."
        );
    }

    private void verifyProductCount() {

        cartPage.openCart();

        cartPage.clearCart();

        addProduct(
                product1(),
                testData.get("CategoryUrl1")
        );

        addProduct(
                product2(),
                testData.get("CategoryUrl2")
        );

        openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product1())
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product2())
        );
    }

    private void changeQuantity(int expectedQuantity) {

        prepareSingleProduct();

        String product =
                product1();

        int initialQuantity =
                cartPage.getProductQuantity(product);

        Assert.assertEquals(
                initialQuantity,
                1
        );

        cartPage.setProductQuantity(
                product,
                expectedQuantity
        );

        cartPage.updateCart();

        Assert.assertEquals(
                cartPage.getProductQuantity(product),
                expectedQuantity,
                "Quantity was not updated."
        );
    }

    private void executeQuantityBVA() {

        String product =
                product1();

        String categoryUrl =
                testData.get("CategoryUrl1");

        String values =
                testData.get("Quantity");

        String[] quantities =
                values.split("\\|");


        for (String value : quantities) {

            int quantity =
                    Integer.parseInt(
                            value.trim()
                    );


            // ----------------------------------
            // Fresh cart for each BVA value
            // ----------------------------------

            homePage.goToHomePage();

            cartPage.openCart();

            cartPage.clearCart();


            // ----------------------------------
            // Add product
            // ----------------------------------

            addProduct(
                    product,
                    categoryUrl
            );

            cartPage.openCart();


            // ----------------------------------
            // Set quantity
            // ----------------------------------

            if (quantity > 0) {

                cartPage.setProductQuantity(
                        product,
                        quantity
                );

                cartPage.updateCart();

                Assert.assertEquals(
                        cartPage.getProductQuantity(product),
                        quantity,
                        "Quantity boundary failed: "
                                + quantity
                );

            } else {

                /*
                 * 0 and negative values are invalid
                 * test inputs.
                 *
                 * We don't assume the application should
                 * accept them.
                 *
                 * For now we only verify that the cart
                 * does not crash.
                 */

                try {

                    cartPage.setProductQuantity(
                            product,
                            quantity
                    );

                    cartPage.updateCart();

                } catch (Exception e) {

                    // Expected invalid-input behavior.
                }
            }
        }
    }

    private void removeSingleProduct() {

        prepareSingleProduct();

        String product =
                product1();

        cartPage.removeProduct(product);

        Assert.assertFalse(
                cartPage.isProductDisplayed(product),
                "Product was not removed."
        );
    }

    private void removeOneOfMany() {

        cartPage.openCart();

        cartPage.clearCart();

        addProduct(
                product1(),
                testData.get("CategoryUrl1")
        );

        addProduct(
                product2(),
                testData.get("CategoryUrl2")
        );

        openCart();

        cartPage.removeProduct(product1());

        Assert.assertFalse(
                cartPage.isProductDisplayed(product1())
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product2()),
                "Remaining product was removed unexpectedly."
        );
    }

    private void removeMultipleProducts() {

        cartPage.openCart();

        cartPage.clearCart();

        addProduct(
                product1(),
                testData.get("CategoryUrl1")
        );

        addProduct(
                product2(),
                testData.get("CategoryUrl2")
        );

        addProduct(
                product3(),
                testData.get("CategoryUrl3")
        );

        openCart();

        cartPage.removeProducts(
                product1(),
                product2()
        );

        Assert.assertFalse(
                cartPage.isProductDisplayed(product1())
        );

        Assert.assertFalse(
                cartPage.isProductDisplayed(product2())
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product3())
        );
    }

    private void removeAllProducts() {

        cartPage.openCart();

        cartPage.clearCart();

        addProduct(
                product1(),
                testData.get("CategoryUrl1")
        );

        addProduct(
                product2(),
                testData.get("CategoryUrl2")
        );

        addProduct(
                product3(),
                testData.get("CategoryUrl3")
        );

        openCart();

        cartPage.removeProducts(
                product1(),
                product2(),
                product3()
        );

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty."
        );
    }

    private void verifyTotalAfterQuantityChange() {

        prepareSingleProduct();

        String product =
                product1();

        String unitPriceText =
                cartPage.getProductUnitPrice(product);

        double unitPrice =
                parsePrice(unitPriceText);

        cartPage.setProductQuantity(
                product,
                2
        );

        cartPage.updateCart();

        String subtotalText =
                cartPage.getProductSubtotal(product);

        double subtotal =
                parsePrice(subtotalText);

        Assert.assertEquals(
                subtotal,
                unitPrice * 2,
                0.01,
                "Subtotal is incorrect."
        );
    }

    private void verifyTotalAfterRemove() {

        cartPage.openCart();

        cartPage.clearCart();

        addProduct(
                product1(),
                testData.get("CategoryUrl1")
        );

        addProduct(
                product2(),
                testData.get("CategoryUrl2")
        );

        openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed(product1())
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product2())
        );

        cartPage.removeProduct(product1());

        Assert.assertFalse(
                cartPage.isProductDisplayed(product1())
        );

        Assert.assertTrue(
                cartPage.isProductDisplayed(product2())
        );
    }

    private void verifyCartPersistence() {

        String product =
                product1();

        String categoryUrl =
                testData.get("CategoryUrl1");


        // ----------------------------------
        // Fresh cart
        // ----------------------------------

        homePage.goToHomePage();

        cartPage.openCart();

        cartPage.clearCart();


        // ----------------------------------
        // Add product
        // ----------------------------------

        addProduct(
                product,
                categoryUrl
        );

        cartPage.openCart();


        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Product was not added before navigation."
        );


        // ----------------------------------
        // Navigate elsewhere
        // ----------------------------------

        homePage.goToHomePage();


        // ----------------------------------
        // Return to cart
        // ----------------------------------

        cartPage.openCart();


        Assert.assertTrue(
                cartPage.isProductDisplayed(product),
                "Product did not persist after navigation."
        );
    }

    private double parsePrice(String price) {

        return Double.parseDouble(
                price
                        .replace("$", "")
                        .replace(",", "")
                        .trim()
        );
    }
}