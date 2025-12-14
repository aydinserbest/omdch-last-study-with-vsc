package com.example.selenium.pom.pages;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.example.selenium.pom.base.BasePage;


public class CheckoutPage extends BasePage {
    private final By firstNameField = By.id("billing_first_name");
    private final By lastNameField = By.id("billing_last_name");
    private final By addressLineoneField = By.id("billing_address_1");
    private final By billingCityField = By.id("billing_city");
    private final By billingPostCodeField = By.id("billing_postcode");
    private final By billingEmailField = By.id("billing_email");
    private final By placeOrderButton = By.id("place_order");
    private final By successNotice = By.cssSelector(".woocommerce-notice");
    private final By clickHereToLoginButton = By.cssSelector(".showlogin");
    private final By userNameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.cssSelector(".woocommerce-button");
    // Overlay DOM’da belirdiğinde yakalayıp login sonrası kaybolmasını beklemek için.
    private static final By overlay = By.cssSelector(".blockUI.blockOverlay");





    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    public CheckoutPage enterFirstName(String firstName) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
        return this;
    }
    public CheckoutPage enterLastName(String lastName) {
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
        return this;
    }
    public CheckoutPage enterAddressLineOne(String addressLineOne) {
        driver.findElement(addressLineoneField).clear();
        driver.findElement(addressLineoneField).sendKeys(addressLineOne);
        return this;
    }
    public CheckoutPage enterCity(String city) {
        driver.findElement(billingCityField).clear();
        driver.findElement(billingCityField).sendKeys(city);
        return this;
    }
    public CheckoutPage enterPostCode(String postCode) {
        driver.findElement(billingPostCodeField).clear();
        driver.findElement(billingPostCodeField).sendKeys(postCode);
        return this;
    }
    public CheckoutPage enterEmail(String email) {
        driver.findElement(billingEmailField).clear();
        driver.findElement(billingEmailField).sendKeys(email);
        return this;
    }
    public String getNotice() {
        return driver.findElement(successNotice).getText();
    }
// place_order butonunun Ajax ile yenilenmesini bekleyip tıklayan metot.
    // Spinner kalktıktan sonra aynı butonu yeniden bulup tıklıyoruz; staleness gerekmiyor.
public OrderConfirmationPage placeOrder() {
    List<WebElement> overlays = driver.findElements(By.cssSelector(".blockUI.blockOverlay"));
    System.out.println("OVERLAY SIZE: " + overlays.size());

    if(!overlays.isEmpty()){
        new WebDriverWait(driver, Duration.ofSeconds(15)).
        until(ExpectedConditions.invisibilityOfAllElements(overlays));
        System.out.println("OVERLAYs ARE INVISIBLE");
    }
    driver.findElement(placeOrderButton).click();
    return new OrderConfirmationPage(driver);
}
/*
alternatif-i
 * private static final By overlay = By.cssSelector(".blockUI.blockOverlay");

public OrderConfirmationPage placeOrder() {
    // Overlay varsa kaybolana kadar bekle (yoksa şart hemen true döner).
    wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));

    // Butonu overlay sonrasında yeniden locate edip kliklenebilir olmasını bekle.
    WebElement placeOrder = wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
    placeOrder.click();

    return new OrderConfirmationPage(driver);
}

 */

    public CheckoutPage clickHereToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(clickHereToLoginButton)).click();
    return this;
    }
    public CheckoutPage clickloginButton() {
        driver.findElement(loginButton).click();
        return this;
    }
    public CheckoutPage enterUserNameField(String userName) {
        driver.findElement(userNameField).sendKeys(userName);
        return this;
    }
    public CheckoutPage enterPasswordField(String password) {
        driver.findElement(userNameField).sendKeys(password);
        return this;
    }
    public CheckoutPage login(String userName, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameField)).sendKeys(userName);
    driver.findElement(passwordField).sendKeys(password);
    driver.findElement(loginButton).click();

    // WooCommerce login boyunca overlay basıyor; kalkana kadar bekle.
    wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));

    // Overlay kaybolduktan sonra billing alanlarının tekrar kullanılabilir olmasını bekle.
    wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
    return this;
    }
    



}
