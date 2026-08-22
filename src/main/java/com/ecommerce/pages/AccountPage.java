package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    private final By pageHeading = By.cssSelector("[data-test='page-title']");
    private final By userMenu = By.cssSelector("[data-test='nav-menu']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return text(pageHeading);
    }

    public boolean isUserMenuVisible() {
        return isVisible(userMenu);
    }
}

