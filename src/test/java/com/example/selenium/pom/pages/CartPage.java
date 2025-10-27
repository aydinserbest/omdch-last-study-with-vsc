package com.example.selenium.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.example.selenium.pom.base.BasePage;


public class CartPage extends BasePage {
    private final By productName = By.cssSelector("td.product-name");
    private final By checkoutButton = By.cssSelector("a.checkout-button");


    public CartPage(WebDriver driver) {
        super(driver);
    }
    public String getProductName() {
        // View cart sayfası yüklenirken tablo kısa süre boş kalıyor; element gelene kadar bekle.
    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productName)
    ).getText();
    }
    /*
     * senaryoya göre ürün adına özel bir bekleme ekleyebilirsin:
     * 
     * public String waitForProduct(String expectedName) {
    wait.until(ExpectedConditions.textToBePresentInElementLocated(productNameCell, expectedName));
    return driver.findElement(productNameCell).getText();
}

     */
    public CheckoutPage clickCheckoutButton() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }

}
