package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Cart icon/link
    By cartLink = By.xpath("//a[contains(@href,'cart')]");

    // Proceed to Checkout button
    By checkoutButton =
            By.xpath("//button[contains(normalize-space(),'Proceed to Checkout')]");


    public void openCart() {

        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(cartLink));

        cart.click();

        System.out.println("Cart link clicked successfully.");

        wait.until(ExpectedConditions.urlContains("/cart"));

        System.out.println("Cart page opened successfully.");
    }


    public boolean isCheckoutButtonVisible() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            checkoutButton));

            System.out.println("Proceed to Checkout button displayed.");

            return true;

        } catch (Exception e) {

            System.out.println("Checkout button not found.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page title: " + driver.getTitle());

            return false;
        }
    }


    public void clickCheckout() {

        WebElement checkout = wait.until(
                ExpectedConditions.elementToBeClickable(
                        checkoutButton));

        checkout.click();

        System.out.println("Proceed to Checkout clicked successfully.");
    }
}