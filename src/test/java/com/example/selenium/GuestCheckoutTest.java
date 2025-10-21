package com.example.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


public class GuestCheckoutTest extends BaseTest {


  @Test
  public void guestCheckoutBlueShoes() {
    WebDriver driver = getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    driver.get("https://askomdch.com/");
    driver.findElement(By.linkText("Store")).click();
    driver.findElement(By.name("s")).sendKeys("Blue");
    driver.findElement(By.cssSelector("button[type='submit'][value='Search']")).click();
    By headingLocator = By.cssSelector(".woocommerce-products-header__title.page-title");
    wait.until(ExpectedConditions.textToBe(headingLocator, "Search results: “Blue”"));
    String headingText = driver.findElement(headingLocator).getText();
    Assert.assertEquals(headingText, "Search results: “Blue”");
    driver.findElement(By.cssSelector("a.add_to_cart_button[data-product_id='1215']")).click();
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[title='View cart']")));
    driver.findElement(By.cssSelector("a[title='View cart']")).click();
    Assert.assertEquals(
        driver.findElement(By.cssSelector("td.product-name")).getText(), "Blue Shoes");
    driver.findElement(By.cssSelector("a.checkout-button")).click();
    driver.findElement(By.id("place_order"));
    driver.findElement(By.id("billing_first_name")).sendKeys("John");
    driver.findElement(By.id("billing_last_name")).sendKeys("Doe");
    driver.findElement(By.id("billing_address_1")).sendKeys("123 Test Street");
    driver.findElement(By.id("billing_city")).sendKeys("Testville");
    driver.findElement(By.id("billing_postcode")).sendKeys("10001");
    driver.findElement(By.id("billing_phone")).sendKeys("5551234567");
    driver.findElement(By.id("billing_email")).sendKeys("john.doe@example.com");
    WebElement initialPlaceOrderButton = driver.findElement(By.id("place_order"));
    wait.until(ExpectedConditions.stalenessOf(initialPlaceOrderButton)); 
    //üstteki stalnesOf tek başına yeterli değil,
    //elementi tekrar locate etmek gerekiyor
    WebElement placeOrderButton = wait.until(
        ExpectedConditions.elementToBeClickable(By.id("place_order")));
    placeOrderButton.click();
    WebElement successNotice = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".woocommerce-notice--success")));
    Assert.assertEquals(successNotice.getText(), "Thank you. Your order has been received.");
  }
  @Test
  public void loginAndCheckout() throws InterruptedException {
    WebDriver driver = getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    driver.get("https://askomdch.com/");
    driver.findElement(By.linkText("Store")).click();
    driver.findElement(By.name("s")).sendKeys("Blue");
    driver.findElement(By.cssSelector("button[type='submit'][value='Search']")).click();
    By headingLocator = By.cssSelector(".woocommerce-products-header__title.page-title");
    wait.until(ExpectedConditions.textToBe(headingLocator, "Search results: “Blue”"));
    String headingText = driver.findElement(headingLocator).getText();
    Assert.assertEquals(headingText, "Search results: “Blue”");
    driver.findElement(By.cssSelector("a.add_to_cart_button[data-product_id='1215']")).click();
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[title='View cart']")));
    driver.findElement(By.cssSelector("a[title='View cart']")).click();
    Assert.assertEquals(
        driver.findElement(By.cssSelector("td.product-name")).getText(), "Blue Shoes");
    driver.findElement(By.cssSelector("a.checkout-button")).click();
    driver.findElement(By.className("showlogin")).click();
    driver.findElement(By.id("username")).sendKeys("johnuser");
    driver.findElement(By.id("password")).sendKeys("newlyaddeduser"); //123@xyz.com
    driver.findElement(By.cssSelector(".woocommerce-button")).click();
    //By.name
    //driver.findElement(By.name("login")).click();
    //name attribute
    //driver.findElement(By.cssSelector("[name='login']")).click();
    //tagname + attribute
    //driver.findElement(By.cssSelector("button[name='login']")).click();
    //full class value, dot between spaces in the value

    //By.cssSelector with class value,
    //value'da aradaki boşluklar yerine nokta konur
    //driver.findElement(By.cssSelector(".woocommerce-button.button.woocommerce-form-login__submit"")).click();
    //value'dan tek değeri başına nokta ile de alabiliriz ama By.cssSelector ile
    //driver.findElement(By.cssSelector(".woocommerce-button")).click();
    //By.className, value'dan tek değer alır,
    //DOM example: woocommerce-button button woocommerce-form-login__submit
    //driver.findElement(By.className("woocommerce-form-login__submit")).click();

    //çoklu
    //driver.findElement(By.cssSelector("button.woocommerce-button[name='login'][type='submit']")).click();
    Thread.sleep(5000);
    WebElement firstName = driver.findElement(By.id("billing_first_name"));
    firstName.clear();
    firstName.sendKeys("John");
    WebElement lastName = driver.findElement(By.id("billing_last_name"));
    lastName.clear();
    lastName.sendKeys("Doe");
    WebElement street = driver.findElement(By.id("billing_address_1"));
    street.clear();
    street.sendKeys("123 Test Street");
    WebElement city = driver.findElement(By.id("billing_city"));
    city.clear();
    city.sendKeys("Testville");
    WebElement postCode = driver.findElement(By.id("billing_postcode"));
    postCode.clear();
    postCode.sendKeys("10001");
    WebElement telephone = driver.findElement(By.id("billing_phone"));
    telephone.clear();
    telephone.sendKeys("5551234567");
    WebElement email = driver.findElement(By.id("billing_email"));
    email.clear();
    email.sendKeys("123@xyz.com");
    /* 
    WebElement initialPlaceOrderButton = driver.findElement(By.id("place_order"));
    wait.until(ExpectedConditions.stalenessOf(initialPlaceOrderButton)); 
    //üstteki stalnesOf tek başına yeterli değil,
    //elementi tekrar locate etmek gerekiyor
    WebElement placeOrderButton = wait.until(
    ExpectedConditions.elementToBeClickable(By.id("place_order")));
    placeOrderButton.click();
    */
    
    // Wait for WooCommerce AJAX overlay to disappear before clicking Place Order
    wait.until(ExpectedConditions.invisibilityOfElementLocated(
        By.cssSelector(".blockUI.blockOverlay")));

    WebElement placeOrderButton = wait.until(
        ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(By.id("place_order"))));
    placeOrderButton.click();


    WebElement successNotice = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".woocommerce-notice--success")));
    Assert.assertEquals(successNotice.getText(), "Thank you. Your order has been received.");
  }
}
