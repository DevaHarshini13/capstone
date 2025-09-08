package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToProduct() {
        driver.get("https://demo.nopcommerce.com/build-your-own-computer");
    }

    public void configureProductAndAddToCart() {
        // Select options required by the product
        driver.findElement(By.id("product_attribute_1")).sendKeys("2.2 GHz Intel Pentium Dual-Core E2200");
        driver.findElement(By.id("product_attribute_2")).sendKeys("2 GB");
        driver.findElement(By.id("product_attribute_3_6")).click(); // 320 GB
        driver.findElement(By.id("product_attribute_4_8")).click(); // Vista Home
        driver.findElement(By.id("product_attribute_5_10")).click(); // Microsoft Office

        // Click Add to Cart
        driver.findElement(By.id("add-to-cart-button-1")).click();
    }
}
