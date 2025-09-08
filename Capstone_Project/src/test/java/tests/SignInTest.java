package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class SignInTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/login");
    }

    @Test
    public void testValidLogin() {
        // Replace with actual registered email and password
        String email = "devaharshinisighakolli@gmail.com";
        String password = "Harshini@321";

        // Enter credentials
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(email);

        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(password);

        // Click Login
        driver.findElement(By.cssSelector("button.login-button")).click();

        // Wait (should use explicit wait ideally)
        try {
            Thread.sleep(2000); // Temporary static wait
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Check if "Log out" link is visible
        boolean isLogoutVisible = driver.findElements(By.linkText("Log out")).size() > 0;
        Assert.assertTrue(isLogoutVisible, "Login failed - 'Log out' link not found.");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
