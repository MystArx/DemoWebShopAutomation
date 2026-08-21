package com.demowebshop.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // =====================================================
    // Navigation
    // =====================================================

    private By shoppingCartLink =
            By.cssSelector("a.ico-cart");

    public void openCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        shoppingCartLink
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/cart")
        );
    }

    // =====================================================
    // Product locators
    // =====================================================

    /*
     * IMPORTANT:
     *
     * We locate the product INSIDE its cart row.
     *
     * This prevents Selenium from accidentally finding
     * a product link elsewhere on the page.
     */

    private By productLink(String productName) {

        return By.xpath(
                "//tr[.//a[normalize-space()='" +
                productName +
                "']]" +
                "//a[normalize-space()='" +
                productName +
                "']"
        );
    }

    private By quantityInput(String productName) {

        return By.xpath(
                "//tr[.//a[normalize-space()='" +
                productName +
                "']]" +
                "//input[contains(@class,'qty-input')]"
        );
    }

    private By removeCheckbox(String productName) {

        return By.xpath(
                "//tr[.//a[normalize-space()='" +
                productName +
                "']]" +
                "//input[@name='removefromcart']"
        );
    }

    private By allRemoveCheckboxes =
            By.name("removefromcart");

    private By updateCartButton =
            By.name("updatecart");

    // =====================================================
    // Product verification
    // =====================================================

    public boolean isProductDisplayed(
            String productName) {

        List<WebElement> elements =
                driver.findElements(
                        productLink(productName)
                );

        return !elements.isEmpty()
                && elements.get(0).isDisplayed();
    }

    public boolean areProductsDisplayed(
            String... productNames) {

        for (String productName : productNames) {

            if (!isProductDisplayed(productName)) {
                return false;
            }
        }

        return true;
    }

    // =====================================================
    // Quantity
    // =====================================================

    public int getProductQuantity(
            String productName) {

        WebElement input =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                quantityInput(productName)
                        )
                );

        return Integer.parseInt(
                input.getAttribute("value")
        );
    }

    public void setProductQuantity(
            String productName,
            int quantity) {

        WebElement input =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                quantityInput(productName)
                        )
                );

        input.clear();

        input.sendKeys(
                String.valueOf(quantity)
        );
    }

    // =====================================================
    // Update cart
    // =====================================================

    public void updateCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        updateCartButton
                )
        ).click();

        /*
         * Do NOT wait for a cart row here.
         *
         * After removing the last product, the cart
         * can legitimately be empty.
         */

        wait.until(
                ExpectedConditions.urlContains("/cart")
        );
    }

    // =====================================================
    // Remove product
    // =====================================================

    public void removeProduct(
            String productName) {

        WebElement checkbox =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                removeCheckbox(productName)
                        )
                );

        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        updateCart();
    }

    public void removeProducts(
            String... productNames) {

        for (String productName : productNames) {

            WebElement checkbox =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    removeCheckbox(productName)
                            )
                    );

            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }

        updateCart();
    }

    // =====================================================
    // Cart state
    // =====================================================

    public boolean isCartEmpty() {

        List<WebElement> checkboxes =
                driver.findElements(
                        allRemoveCheckboxes
                );

        return checkboxes.isEmpty();
    }

    public void clearCart() {

        List<WebElement> checkboxes =
                driver.findElements(
                        allRemoveCheckboxes
                );

        if (checkboxes.isEmpty()) {
            return;
        }

        for (WebElement checkbox : checkboxes) {

            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }

        updateCart();
    }

    // =====================================================
    // Prices
    // =====================================================

    public String getProductUnitPrice(
            String productName) {

        By priceLocator =
                By.xpath(
                        "//tr[.//a[normalize-space()='" +
                        productName +
                        "']]" +
                        "//*[contains(@class,'product-unit-price')]"
                );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        priceLocator
                )
        ).getText();
    }

    public String getProductSubtotal(
            String productName) {

        By subtotalLocator =
                By.xpath(
                        "//tr[.//a[normalize-space()='" +
                        productName +
                        "']]" +
                        "//*[contains(@class,'product-subtotal')]"
                );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        subtotalLocator
                )
        ).getText();
    }
}