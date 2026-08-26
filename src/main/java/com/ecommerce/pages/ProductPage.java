package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.net.URI;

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
        wait.until(webDriver -> "1".equals(
                webDriver.findElement(cartQuantity).getDomProperty("textContent").trim()
        ));
        return this;
    }

    public CartPage openCart() {
        String cartPath = wait.until(ExpectedConditions.presenceOfElementLocated(cartLink))
                .getDomAttribute("href");
        driver.get(URI.create(driver.getCurrentUrl()).resolve(cartPath).toString());
        waitForUrlContains("/checkout");
        return new CartPage(driver);
    }
}
