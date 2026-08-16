package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage {

    WebDriver driver;

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    By topRated = By.linkText("Top Rated");
    By kidsWear = By.linkText("Kids Wear");
    By mensWear = By.linkText("Mens Wear");
    By womensWear = By.linkText("Women's Wear");
    By allProducts = By.linkText("All Products");

    public void openHomePage() {
        driver.get("https://hexaclothes.netlify.app/");
    }

    public void clickTopRated() {
        driver.findElement(topRated).click();
    }

    public void clickKidsWear() {
        driver.findElement(kidsWear).click();
    }

    public void clickMensWear() {
        driver.findElement(mensWear).click();
    }

    public void clickWomensWear() {
        driver.findElement(womensWear).click();
    }

    public void clickAllProducts() {
        driver.findElement(allProducts).click();
    }
}