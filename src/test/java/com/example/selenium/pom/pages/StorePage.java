package com.example.selenium.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.example.selenium.pom.base.BasePage;

public class StorePage extends BasePage{
    // Centralize the Unicode quotes so every assertion uses the same characters.
    private static final String LEFT_QUOTE = "\u201C";   // “
    private static final String RIGHT_QUOTE = "\u201D";  // ”

    private final By searchField = By.name("s");
    private final By searchButton = By.cssSelector("button[type='submit'][value='Search']");
    private final By resultsHeading = By.cssSelector(".woocommerce-products-header__title.page-title");
    private final By viewCartLink = By.cssSelector("a[title='View cart']");

    public StorePage(WebDriver driver) {
        super(driver); // BasePage sets up driver + wait.
    }

    public StorePage loadPage() {
        load("/store");
        return this;
    }
        // Fluent action: fill the search field with the provided term and submit the form at runtime.
    public StorePage searchFor(String term) {
    // Wait for the search box to be usable before typing.
    WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
    input.clear();                     // Clear any previous value to avoid concatenation.
    input.sendKeys(term);              // Type the dynamic term supplied by the test.
    driver.findElement(searchButton).click(); // Click the search button to trigger results.
    return this;                       // Return the same page object for fluent chaining.
    }
    // Synchronization helper: wait until the heading shows the expected, term-specific text.
    // Wait until the heading text matches the expected dynamic value before returning to the test.
    public StorePage waitForResultsHeading(String term) {
        wait.until(ExpectedConditions.textToBe(resultsHeading, buildResultsHeading(term))); // Pause until DOM updates.
        return this; // Allow chaining back to the caller.
    }

    // Build the expected heading by wrapping the dynamic term with the typographic quotes.
    public String buildResultsHeading(String term) {
    // The DOM re-renders the same <h1> element with the new term, so we compose the string here.
    return "Search results: " + LEFT_QUOTE + term + RIGHT_QUOTE;
    }

    // Retrieve the current heading text through the page object instead of the test touching WebDriver directly.
    public String getResultsHeadingText() {
    // Reading through the POM keeps the test layer clean and resilient.
    return driver.findElement(resultsHeading).getText();
    }
    // Generate a locator for the “Add to cart” link whose aria-label embeds the product name.
    private By addToCartElement(String productName) {
        //return By.cssSelector("a[aria-label='Add “"+productName+"” to your cart']");
        return By.cssSelector("a[aria-label='Add " + LEFT_QUOTE + productName + RIGHT_QUOTE + " to your cart']");
    }
    
    public StorePage clickAddToCartFor(String productName) {
        By addToCartButton = addToCartElement(productName);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        return this;

    }
    public CartPage clickViewCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        return new CartPage(driver);
    }
    //elementToBeClickable hem görünür hem de enabled olmasını bekler; 
    //driver.findElement(viewCartLink).click(); gibi ikinci findElement çağrısına gerek kalmaz.

}

/*
     * ExpectedConditions.textToBe(By locator, String value) arka planda şu adımları izler:

Verdiğin By locator’ı kullanarak elementi yeniden bulur.
Bulduğu element üzerinde getText() çağırır.
Dönen metni equals(value) ile karşılaştırır.
Yani locator’ın attribute değerine değil, tam olarak WebElement.getText() sonucuna bakar. Metin eşleşene kadar wait tekrar dener; eşleşirse true, süre dolarsa TimeoutException döner.
     */
    /*
     * ExpectedConditions.textToBe(By locator, String value) bir By locator bekler; bu satırda resultsHeading zaten By olduğu için doğru kullanımdır. İstersen aynı beklemeyi farklı şekillerde de yazabilirsin:
wait.until(driver -> driver.findElement(resultsHeading).getText().equals(buildResultsHeading(term)));
wait.until(ExpectedConditions.textMatches(resultsHeading, Pattern.compile(Pattern.quote(buildResultsHeading(term)))));
WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(resultsHeading)); ardından Assert.assertEquals(heading.getText(), buildResultsHeading(term));
Bu alternatifler de runtime’da heading metninin beklenen değere dönmesini sağlar; hangisi okunabilir geliyorsa onu seçebilirsin.
     */
/* 
    public StorePage enterTextInSearchFld(String txt) {
        driver.findElement(searchFld).sendKeys(txt);
        return this;
    }
    public StorePage clickSearchBtn() {
        driver.findElement(searchBtn).click();
        return this;
    }
        */
