package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By productTitle = By.cssSelector("[data-test='product-title']");
    private final By productQuantity = By.cssSelector("[data-test='product-quantity']");
    private final By cartTotal = By.cssSelector("[data-test='cart-total']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String productTitle() {
        return text(productTitle);
    }

    public String productQuantity() {
        return wait.until(driver -> driver.findElement(productQuantity).getAttribute("value"));
    }

    public String total() {
        return text(cartTotal);
    }
}

