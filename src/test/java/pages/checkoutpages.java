package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkoutpages {

	WebDriver driver;

    By firstName = By.id("first-name");                
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");

    public checkoutpages(WebDriver driver) {
        this.driver = driver;
    }

    public void enterDetails(String fName, String lName, String zip) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(postalCode).sendKeys(zip);
        driver.findElement(continueBtn).click();
    }

    public void finishOrder() {
        driver.findElement(finishBtn).click();
}
    
}
