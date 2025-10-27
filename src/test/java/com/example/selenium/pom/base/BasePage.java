package com.example.selenium.pom.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected final WebDriver driver;                     // Browser control shared by all pages.
    protected final WebDriverWait wait;                   // Single explicit wait per page object.


    public BasePage(WebDriver driver) {
        this.driver = driver; // Keep the browser reference.
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Reuse timeout everywhere.
    }
    public void load(String endpoint) {
        driver.get("https://askomdch.com/" + endpoint);
    }
}
