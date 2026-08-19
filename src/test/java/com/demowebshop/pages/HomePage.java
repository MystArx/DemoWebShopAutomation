package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By product(String productName) {
        return By.linkText(productName);
    }

    public void selectProduct(String productName) {

        driver.findElement(product(productName)).click();
    }
}