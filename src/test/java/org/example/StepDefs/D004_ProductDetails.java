package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P002_Register;
import org.example.pages.P004_ProductDetails;
import org.example.pages.P005_Cart;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class D004_ProductDetails {
   P004_ProductDetails product = new P004_ProductDetails();
   P002_Register register = new P002_Register();
   P005_Cart cart =new P005_Cart();
    SoftAssert soft = new SoftAssert();
    Faker fake = new Faker();
    WebDriver driver;
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

    @Given("Click on a lighting category on the home page and go to Lamps")
    public void ClickOnALightingCategoryOnTheHomePageAndGoToLamps() {
        register.removeCookies.click();
        cart.category.click();
        cart.subcategory.click();
    }

    @When("Click on “Add to Bag” button on a random product and Click on the same product and add it to the bag")
    public void clickOnAddToBagButtonOnARandomProductAndClickOnTheSameProductAndAddItToTheBag() throws InterruptedException {
        int i = fake.number().numberBetween(1,12);
        By cartIcon = cart.RandomProductToCart(i);
        Hooks.driver.findElement(cartIcon).click();
        Thread.sleep(1500);
        By productRandom = cart.RandomProductDetails(i);
        Hooks.driver.findElement(productRandom).click();
        product.addtobaglocator.click();
        Thread.sleep(1500);
        product.goToBagPage.click();
    }


}
