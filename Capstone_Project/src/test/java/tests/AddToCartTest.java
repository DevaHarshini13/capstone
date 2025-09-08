package tests;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;
import pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.time.Duration;

public class AddToCartTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Set ChromeDriver path if needed:
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Open login page
        driver.get("https://demo.nopcommerce.com/login");

        // Perform login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("devaharshinisighakolli@gmail.com", "Harshini@321");
    }

    @Test
    public void testAddToCartAndCheckout() {
        ProductPage productPage = new ProductPage(driver);
        productPage.navigateToProduct();
        productPage.configureProductAndAddToCart();

        // ✅ Wait for the green bar (success notification) to disappear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for the notification bar to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.bar-notification.success")));

        // Wait for it to disappear (auto-dismisses in 5 seconds typically)
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.bar-notification.success")));

        // ✅ Now click on the cart icon (nothing should block it now)
        wait.until(ExpectedConditions.elementToBeClickable(By.className("cart-label"))).click();

        // ✅ Agree to terms and proceed to checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.id("termsofservice"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        // ✅ Assert checkout page is reached
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Navigated to: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("checkout"), "Did not navigate to checkout page.");
    }
}