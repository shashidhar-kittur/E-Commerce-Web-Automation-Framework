package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {
    private final By searchInput = By.cssSelector("[data-test='search-query']");
    private final By searchButton = By.cssSelector("[data-test='search-submit']");
    private final By productNames = By.cssSelector("a[data-test^='product-'] h5");
    private final By searchSummary = By.xpath("//h3[starts-with(normalize-space(),'Searched for:')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        return this;
    }

    public HomePage searchFor(String query) {
        type(searchInput, query);
        click(searchButton);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(searchSummary, query));
        wait.until(webDriver -> {
            List<WebElement> results = webDriver.findElements(productNames);
            String normalizedQuery = query.toLowerCase();
            return !results.isEmpty() && results.stream()
                    .map(WebElement::getText)
                    .map(String::toLowerCase)
                    .allMatch(name -> name.contains(normalizedQuery));
        });
        return this;
    }

    public List<String> productNames() {
        return driver.findElements(productNames).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public ProductPage openProduct(String productName) {
        By productLink = By.xpath(
                "//a[starts-with(@data-test,'product-')][.//h5[normalize-space()='"
                        + productName + "']]"
        );
        click(productLink);
        waitForUrlContains("/product/");
        return new ProductPage(driver);
    }
}
