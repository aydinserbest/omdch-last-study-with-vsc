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
  public void guestCheckoutBlueShoes2() {
   new HomePage(getDriver()).loadPage()
    .navigateToStoreUsingMenu()
    .searchFor("Blue")
    .waitForResultsHeading("Blue")
    .clickAddToCartFor("Blue Shoes")
    .clickViewCart()
    .clickCheckoutButton()
    .enterFirstName("John")
    .enterLastName("Doe")
    .enterAddressLineOne("San Francisco")
    .enterCity("San Francisco")
    .enterPostCode("99999")
    .enterEmail("john.doe@example.com")
    .placeOrder();              // Overlay hâlâ kapanmadıysa intercept gelir

  }

  
}


  

