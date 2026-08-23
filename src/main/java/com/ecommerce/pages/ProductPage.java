package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {
    private final By productName = By.cssSelector("[data-test='product-name']");
    private final By addToCartButton = By.cssSelector("[data-test='add-to-cart']");
    private final By cartLink = By.cssSelector("[data-test='nav-cart']");
    private final By cartQuantity = By.cssSelector("[data-test='cart-quantity']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String name() {
        return text(productName);
    }

    public ProductPage addToCart() {
        click(addToCartButton);
        wait.until(ExpectedConditions.textToBe(cartQuantity, "1"));
        return this;
    }

    public CartPage openCart() {
        click(cartLink);
        waitForUrlContains("/checkout");
        return new CartPage(driver);
    }
}

