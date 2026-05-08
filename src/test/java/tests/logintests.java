package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import pages.cartpage;
import pages.checkoutpages;
import pages.loginpages;
import pages.productpage;

public class logintests {

	public static void main(String[] args) throws InterruptedException {

        // open browser

        WebDriver driver = new ChromeDriver();          
        driver.manage().window().maximize();

        // open site
        driver.get("https://www.saucedemo.com/");

        // create object of page class
        loginpages login = new loginpages(driver);
        productpage product = new productpage(driver);
        cartpage cart = new cartpage(driver);
        checkoutpages checkout = new checkoutpages(driver);

        // perform login
        login.login("standard_user", "secret_sauce");
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
        
        product.addProductToCart();

        product.openCart();

        cart.clickCheckout();
  
        
        checkout.enterDetails("John","Doe","12345");
        

        checkout.finishOrder();

        System.out.println("Login executed");

        driver.quit();
    }
}

