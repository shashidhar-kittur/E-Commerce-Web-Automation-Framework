package com.ecommerce.tests;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.models.BillingAddress;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    @Test(description = "A signed-in customer can complete checkout details")
    public void customerCanReachOrderConfirmation() {
        String baseUrl = ConfigManager.get("base.url");

        new LoginPage(driver())
                .open(baseUrl)
                .loginAs(
                        ConfigManager.get("customer.email"),
                        ConfigManager.get("customer.password")
                );

        CheckoutPage checkoutPage = new HomePage(driver())
                .open(baseUrl)
                .searchFor("Thor Hammer")
                .openProduct("Thor Hammer")
                .addToCart()
                .openCart()
                .proceedToCheckout()
                .continueAsSignedInCustomer()
                .enterBillingAddress(new BillingAddress(
                        "India",
                        "560001",
                        "42",
                        "MG Road",
                        "Bengaluru",
                        "Karnataka"
                ))
                .choosePaymentMethod("Cash on Delivery");

        Assert.assertTrue(
                checkoutPage.isReadyToConfirm(),
                "Order confirmation should be enabled after checkout details are complete"
        );
    }
}
