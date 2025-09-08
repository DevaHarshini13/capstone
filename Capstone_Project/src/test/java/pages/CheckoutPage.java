package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;

    By shoppingCartLink = By.linkText("Shopping cart");
    By termsCheckbox = By.id("termsofservice");
    By checkoutButton = By.id("checkout");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void proceedToCheckout() {
        driver.findElement(shoppingCartLink).click();
        driver.findElement(termsCheckbox).click();
        driver.findElement(checkoutButton).click();
    }
}