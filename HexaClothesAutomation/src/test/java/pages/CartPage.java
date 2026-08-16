package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Add to Cart
    By addToCartButton =
            By.xpath("//button[contains(normalize-space(),'Add to Cart')]");

    // Cart link
    By cartLink =
            By.xpath("//a[contains(@href,'cart')]");

    // Quantity
    By quantity =
            By.xpath("//span[contains(@class,'bg-gray-100')]");

    // Proceed to Checkout
    By checkoutButton =
            By.xpath("//button[contains(normalize-space(),'Proceed to Checkout')]");


    public void clickAddToCart() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton));

        button.click();

        System.out.println("Add to Cart clicked successfully.");
    }


    public void openCart() {

        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(cartLink));

        cart.click();

        System.out.println("Cart link clicked.");

        wait.until(ExpectedConditions.urlContains("/cart"));

        System.out.println("Cart page opened successfully.");
    }


    public boolean isProductPresent() {

        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(quantity));

            return true;

        } catch (Exception e) {
            return false;
        }
    }


    public boolean isCheckoutButtonVisible() {

        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            checkoutButton));

            return true;

        } catch (Exception e) {

            System.out.println("Checkout button not found.");
            System.out.println("URL: " + driver.getCurrentUrl());
            System.out.println("Title: " + driver.getTitle());

            return false;
        }
    }


    public void clickCheckout() {

        WebElement checkout = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton));

        checkout.click();

        System.out.println("Proceed to Checkout clicked.");
    }
}