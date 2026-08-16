package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage {

    WebDriver driver;

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
    }

    // First product Add to Cart button
    By firstAddToCartButton =
            By.xpath("(//button[contains(text(),'Add to Cart')])[1]");

    // All Add to Cart buttons
    By allAddToCartButtons =
            By.xpath("//button[contains(text(),'Add to Cart')]");

    // Click first product Add to Cart
    public void clickAddToCart() {
        driver.findElement(firstAddToCartButton).click();
    }

    // Check whether Add to Cart button is displayed
    public boolean isAddToCartButtonDisplayed() {
        return driver.findElement(firstAddToCartButton).isDisplayed();
    }

    // Get number of Add to Cart buttons
    public int getAddToCartButtonCount() {
        return driver.findElements(allAddToCartButtons).size();
    }
}