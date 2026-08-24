package com.ecommerce.pages;

import com.ecommerce.models.BillingAddress;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private final By signedInMessage = By.xpath("//p[contains(.,'already logged in')]");
    private final By proceedFromSignIn = By.cssSelector("[data-test='proceed-2']");
    private final By country = By.cssSelector("[data-test='country']");
    private final By postalCode = By.cssSelector("[data-test='postal_code']");
    private final By houseNumber = By.cssSelector("[data-test='house_number']");
    private final By street = By.cssSelector("[data-test='street']");
    private final By city = By.cssSelector("[data-test='city']");
    private final By state = By.cssSelector("[data-test='state']");
    private final By proceedFromAddress = By.cssSelector("[data-test='proceed-3']");
    private final By paymentMethod = By.cssSelector("[data-test='payment-method']");
    private final By confirmButton = By.cssSelector("[data-test='finish']");
    private final By paymentHeading = By.xpath("//h3[normalize-space()='Payment']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage continueAsSignedInCustomer() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signedInMessage));
        click(proceedFromSignIn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(country));
        return this;
    }

    public CheckoutPage enterBillingAddress(BillingAddress address) {
        selectByVisibleText(country, address.country());
        type(postalCode, address.postalCode());
        type(houseNumber, address.houseNumber());
        type(street, address.street());
        type(city, address.city());
        type(state, address.state());
        click(proceedFromAddress);
        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentHeading));
        return this;
    }

    public CheckoutPage choosePaymentMethod(String method) {
        selectByVisibleText(paymentMethod, method);
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
        return this;
    }

    public boolean isReadyToConfirm() {
        return driver.findElement(confirmButton).isEnabled();
    }
}

