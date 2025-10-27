package com.example.selenium.pom;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import org.testng.annotations.Test;

import com.example.selenium.pom.base.BaseTest;
import com.example.selenium.pom.pages.ProductPage;
import com.example.selenium.pom.pages.StorePage;

public class LoadExamplesTest extends BaseTest {
    @Test
    public void productPageLoadsFromDeepLink() {
        ProductPage productPage = new ProductPage(getDriver())
                .loadPage("blue-shoes");

        // Ürün başlığı doğru mu?
        assertEquals(productPage.getProductTitle(), "Blue Shoes");

        // Fiyat etiketi görünüyor mu?
        assertTrue(productPage.isPriceDisplayed());

        // “Add to cart” butonu tıklanabilir mi?
        assertTrue(productPage.canAddToCart());

        // Ürün galerisi render edildi mi?
        assertTrue(productPage.isGalleryVisible());
    }

    @Test
    public void storePageLoadsDirectly() {
        String term = "Blue";

        StorePage storePage = new StorePage(getDriver())
                .loadPage();

        assertEquals(storePage.getResultsHeadingText(), "Store");

        storePage.searchFor(term)
                .waitForResultsHeading(term);

        assertEquals(storePage.getResultsHeadingText(), storePage.buildResultsHeading(term));
    }
}
