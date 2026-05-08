package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpages {

    WebDriver driver;

    // locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");

    // constructor
    public loginpages(WebDriver driver) {
        this.driver = driver;
    }

    // action
    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}