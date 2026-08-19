package com.demowebshop.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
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

    public void addToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();

        handleAlertIfPresent();
    }

    private void handleAlertIfPresent() {

        try {

            String alertText = driver.switchTo()
                                     .alert()
                                     .getText();

            driver.switchTo()
                   .alert()
                   .accept();

            if (alertText.toLowerCase().contains("failed")) {

                throw new AssertionError(
                        "Application failed to add product to cart. Alert: "
                                + alertText
                );
            }

        } catch (NoAlertPresentException e) {

            // No alert means the operation can continue.
        }
    }
}