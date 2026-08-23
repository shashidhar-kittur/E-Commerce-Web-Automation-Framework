package com.ecommerce.tests;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductSearchCartTest extends BaseTest {
    private static final String PRODUCT = "Thor Hammer";

    @Test(description = "A shopper can search for an available product")
    public void shopperCanSearchForAProduct() {
        List<String> results = new HomePage(driver())
                .open(ConfigManager.get("base.url"))
                .searchFor(PRODUCT)
                .productNames();

        Assert.assertEquals(results, List.of(PRODUCT));
    }

    @Test(description = "A shopper can add a searched product to the cart")
    public void shopperCanAddProductToCart() {
        ProductPage productPage = new HomePage(driver())
                .open(ConfigManager.get("base.url"))
                .searchFor(PRODUCT)
                .openProduct(PRODUCT);

        Assert.assertEquals(productPage.name(), PRODUCT);

        CartPage cartPage = productPage.addToCart().openCart();
        Assert.assertEquals(cartPage.productTitle(), PRODUCT);
        Assert.assertEquals(cartPage.productQuantity(), "1");
        Assert.assertFalse(cartPage.total().isBlank(), "Cart total should be displayed");
    }
}
