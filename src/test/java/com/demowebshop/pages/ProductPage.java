package com.demowebshop.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By addToCartButton =
            By.cssSelector("input[value='Add to cart']");
    
    private By addToWishlistButton =
            By.cssSelector("input[value='Add to wishlist']");

    public void addToCart() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        );

        button.click();

        try {

            WebDriverWait alertWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            Alert alert = alertWait.until(
                    ExpectedConditions.alertIsPresent()
            );

            String alertText = alert.getText();

            alert.accept();

            throw new AssertionError(
                    "Add to Cart failed. Application alert: "
                    + alertText
            );

        } catch (TimeoutException e) {

            // No alert appeared.
            // Continue to the next step.
        }
    }
    
    public void addToWishlist() {

        WebElement button =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                addToWishlistButton
                        )
                );

        button.click();

        try {

            WebDriverWait alertWait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(5)
                    );

            Alert alert =
                    alertWait.until(
                            ExpectedConditions.alertIsPresent()
                    );

            String text = alert.getText();

            alert.accept();

            throw new AssertionError(
                    "Add to Wishlist failed: " + text
            );

        } catch (TimeoutException e) {

            // No failure alert.
        }
    }
}