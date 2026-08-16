package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHomePage() {

        driver.get("https://hexaclothes.netlify.app/");

        wait.until(d ->
                d.getCurrentUrl().contains("hexaclothes.netlify.app"));
    }

    public String getTitle() {

        return driver.getTitle();
    }

    public boolean logoDisplayed() {

        try {

            By logo = By.xpath("//img");

            return wait.until(
                    d -> d.findElement(logo).isDisplayed());

        } catch (Exception e) {

            return false;
        }
    }
}