package com.example.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.selenium.pom.base.BaseTest;
import com.example.selenium.pom.pages.CartPage;
import com.example.selenium.pom.pages.CheckoutPage;
import com.example.selenium.pom.pages.HomePage;
import com.example.selenium.pom.pages.OrderConfirmationPage;
import com.example.selenium.pom.pages.StorePage;


public class GuestCheckoutTest extends BaseTest {


  @Test
  public void guestCheckoutBlueShoes() {
    // Use a single variable for the dynamic search term so the flow remains data-driven.
    String term = "Blue";
    StorePage storePage = new HomePage(getDriver()).loadPage()
        .navigateToStoreUsingMenu()
        .searchFor(term)
        .waitForResultsHeading(term)
        .clickAddToCartFor("Blue Shoes");

    Assert.assertEquals(
        storePage.getResultsHeadingText(),           // POM’dan DOM metnini oku
        storePage.buildResultsHeading(term)          // Beklenen stringi yine POM’dan üret
    );
    CartPage cartPage = storePage.clickViewCart();

    Assert.assertEquals(
        cartPage.getProductName(), "Blue Shoes");
    CheckoutPage checkoutPage = cartPage.clickCheckoutButton();
    OrderConfirmationPage orderConfirmationPage = checkoutPage.
        enterFirstName("John").
        enterLastName("Doe").
        enterAddressLineOne("San Fransisco").
        enterCity("San Fransisco").
        enterPostCode("10001").
        enterEmail("john.doe@example.com").
        placeOrder();

        Assert.assertEquals(
        orderConfirmationPage.getSuccessMessage(),
        "Thank you. Your order has been received."
);
    
    
  }
  @Test
  public void loginAndCheckout() throws InterruptedException {
     // Use a single variable for the dynamic search term so the flow remains data-driven.
    String term = "Blue";
    StorePage storePage = new HomePage(getDriver()).loadPage()
        .navigateToStoreUsingMenu()
        .searchFor(term)
        .waitForResultsHeading(term)
        .clickAddToCartFor("Blue Shoes");

    Assert.assertEquals(
        storePage.getResultsHeadingText(),           // POM’dan DOM metnini oku
        storePage.buildResultsHeading(term)          // Beklenen stringi yine POM’dan üret
    );
    CartPage cartPage = storePage.clickViewCart();

    Assert.assertEquals(
        cartPage.getProductName(), "Blue Shoes");
    CheckoutPage checkoutPage = cartPage.clickCheckoutButton();
     checkoutPage.clickHereToLogin();

     OrderConfirmationPage orderConfirmationPage = 
        checkoutPage.
        login("johnuser", "newlyaddeduser").  //123@xyz.com
        enterFirstName("John").
        enterLastName("Doe").
        enterAddressLineOne("San Fransisco").
        enterCity("San Fransisco").
        enterPostCode("10001").
        enterEmail("john.doe@example.com").
        placeOrder();

        Assert.assertEquals(
        orderConfirmationPage.getSuccessMessage(),
        "Thank you. Your order has been received.");
  }
}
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
    
