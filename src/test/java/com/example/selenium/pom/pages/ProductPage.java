package com.example.selenium.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.example.selenium.pom.base.BasePage;

public class ProductPage extends BasePage{
    private final By titleLocator = By.cssSelector("h1.product_title");                 // ürün başlığı
    private final By priceLocator = By.cssSelector("p.price");                          // fiyat alanı
    private final By addToCartButton = By.cssSelector("button.single_add_to_cart_button");
    private final By galleryLocator = By.cssSelector(".woocommerce-product-gallery");   // görsel galerisi

    public ProductPage(WebDriver driver) { super(driver); }

    public ProductPage loadPage(String slug) {
        load("/product/" + slug + "/"); // BasePage.load("/product/blue-shoes/")
        return this;
    }
public String getProductTitle() {
        WebElement titleEl = wait.until(ExpectedConditions.visibilityOfElementLocated(titleLocator));
        return titleEl.getText();
    }

    public boolean isPriceDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(priceLocator)).isDisplayed();
    }

    public boolean canAddToCart() {
        return wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).isEnabled();
    }

    public boolean isGalleryVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(galleryLocator)).isDisplayed();
    }
}
