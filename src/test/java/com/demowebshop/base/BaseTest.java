package com.demowebshop.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

    public static WebDriver driver;

    public static void initializeDriver() {

        setDriver(new FirefoxDriver());

        getDriver().manage().window().maximize();

        getDriver().manage()
               .timeouts()
               .implicitlyWait(Duration.ofSeconds(5));

        getDriver().get("https://demowebshop.tricentis.com/");
    }

    public static void quitDriver() {

        if (getDriver() != null) {
            getDriver().quit();
            setDriver(null);
        }
    }

	public static WebDriver getDriver() {
		return driver;
	}

	public static void setDriver(WebDriver driver) {
		BaseTest.driver = driver;
	}
}