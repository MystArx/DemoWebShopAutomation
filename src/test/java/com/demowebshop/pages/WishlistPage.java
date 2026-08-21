package com.demowebshop.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WishlistPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public WishlistPage(WebDriver driver) {

        this.driver = driver;

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10)
                );
    }

    private By wishlistLink =
            By.cssSelector("a.ico-wishlist");

    private By updateWishlistButton =
            By.cssSelector("input[name='updatecart']");

    private By wishlistRows =
            By.cssSelector("table.cart tr.cart-item");

    private By wishlistProduct(String productName) {

        return By.xpath(
                "//tr[contains(@class,'cart-item')]" +
                "//a[normalize-space()='" +
                productName +
                "']"
        );
    }

    private By removeCheckbox(String productName) {

        return By.xpath(
                "//tr[contains(@class,'cart-item')]" +
                "[.//a[normalize-space()='" +
                productName +
                "']]" +
                "//input[@name='removefromcart']"
        );
    }

    public void openWishlist() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        wishlistLink
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains(
                        "/wishlist"
                )
        );
    }

    public boolean isProductDisplayed(
            String productName) {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            wishlistProduct(productName)
                    )
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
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

        updateWishlist();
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

        updateWishlist();
    }

    public void updateWishlist() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        updateWishlistButton
                )
        ).click();
    }

    public boolean isWishlistEmpty() {

        List<WebElement> rows =
                driver.findElements(wishlistRows);

        return rows.isEmpty();
    }

    public void clearWishlist() {

        List<WebElement> checkboxes =
                driver.findElements(
                        By.cssSelector(
                                "input[name='removefromcart']"
                        )
                );

        for (WebElement checkbox : checkboxes) {

            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }

        if (!checkboxes.isEmpty()) {
            updateWishlist();
        }
    }
}