package com.ecommerce.tests;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.pages.AccountPage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(description = "A registered customer can sign in")
    public void customerCanLogin() {
        AccountPage accountPage = new LoginPage(driver())
                .open(ConfigManager.get("base.url"))
                .loginAs(
                        ConfigManager.get("customer.email"),
                        ConfigManager.get("customer.password")
                );

        Assert.assertEquals(accountPage.heading(), "My account");
        Assert.assertTrue(accountPage.isUserMenuVisible(), "Customer menu should be visible");
    }
}
