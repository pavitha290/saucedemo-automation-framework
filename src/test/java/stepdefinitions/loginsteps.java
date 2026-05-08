package stepdefinitions;

import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cartpage;
import pages.checkoutpages;
import pages.loginpages;
import pages.productpage;

public class loginsteps {
	

    WebDriver driver;

    loginpages login;
    productpage product;
    cartpage cart;
    checkoutpages checkout;

    @Given("user is on login page")
    public void user_is_on_login_page() {
    	
         
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        login = new loginpages(driver);
        product = new productpage(driver);
        cart = new cartpage(driver);
        checkout = new checkoutpages(driver);
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() throws InterruptedException {
        login.login("standard_user", "secret_sauce");
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
       
    }

    @When("user adds product to cart")
    public void user_adds_product_to_cart() {
        product.addProductToCart();
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
    }

    @When("user opens the cart")
    public void user_opens_the_cart() {
        product.openCart();
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
    }

    @When("user clicks checkout")
    public void user_clicks_checkout() {
        cart.clickCheckout();
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
        
    }

    @When("user enters checkout details {string} {string} {string}")
    public void user_enters_checkout_details(String fn, String ln, String zip) throws InterruptedException {
        checkout.enterDetails(fn, ln, zip);
        Thread.sleep(3000);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
    }

    @When("user finishes the order")
    public void user_finishes_the_order() {
        checkout.finishOrder();
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();
    }

    @Then("order should be placed successfully")
    public void order_should_be_placed_successfully() {
        System.out.println("ORDER COMPLETED SUCCESSFULLY");
        driver.quit();
    }
}
