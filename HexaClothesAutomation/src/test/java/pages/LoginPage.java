package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By loginMenu = By.xpath("//button[contains(text(),'Login')]");
    By email = By.xpath("//input[@placeholder='Enter your email']");
    By password = By.xpath("//input[@placeholder='Enter your password']");
    By loginButton = By.xpath("//form//button[contains(text(),'Login')]");

    public void openLoginPage() {
        driver.findElement(loginMenu).click();
    }

    public void enterEmail(String mail) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String mail, String pass) {
        openLoginPage();
        enterEmail(mail);
        enterPassword(pass);
        clickLogin();
    }
}