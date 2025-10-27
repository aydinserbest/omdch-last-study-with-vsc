package com.example.selenium.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.example.selenium.pom.base.BasePage;

public class HomePage extends BasePage{
    private final By storeMenuLink = By.linkText("Store");

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public HomePage loadPage() {
        load("/");
        return this;
    }
    public StorePage navigateToStoreUsingMenu() {
        driver.findElement(storeMenuLink).click();
        return new StorePage(driver);
    }
    
}
