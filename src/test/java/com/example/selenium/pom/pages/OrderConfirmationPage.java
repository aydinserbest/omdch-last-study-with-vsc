package com.example.selenium.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.example.selenium.pom.base.BasePage;


public class OrderConfirmationPage extends BasePage {
        private final By successNotice = By.cssSelector(".woocommerce-notice--success");


    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }
    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successNotice)).getText();
    }

}
