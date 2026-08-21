package com.demowebshop.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String BASE_URL =
            "https://demowebshop.tricentis.com";

    public HomePage(WebDriver driver) {

        this.driver = driver;

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10)
                );
    }

    private By product(String productName) {

        return By.linkText(productName);
    }

    public void openCategory(String categoryUrl) {

        driver.get(
                BASE_URL + categoryUrl
        );

        wait.until(
                ExpectedConditions.urlContains(
                        categoryUrl
                )
        );
    }

    public void selectProduct(String productName) {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        product(productName)
                )
        ).click();
    }

    public void goToHomePage() {

        driver.get(
                BASE_URL + "/"
        );

        wait.until(
                ExpectedConditions.urlToBe(
                        BASE_URL + "/"
                )
        );
    }
}