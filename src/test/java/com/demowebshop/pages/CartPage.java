package com.demowebshop.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By shoppingCartLink =
            By.cssSelector("a.ico-cart");

    public void openCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(shoppingCartLink)
        ).click();
    }

    public boolean isProductDisplayed(String productName) {

        By productNameLocator =
                By.xpath(
                    "//table[contains(@class,'cart')]"
                    + "//a[normalize-space()='" + productName + "']"
                );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productNameLocator
                )
        ).isDisplayed();
    }
}