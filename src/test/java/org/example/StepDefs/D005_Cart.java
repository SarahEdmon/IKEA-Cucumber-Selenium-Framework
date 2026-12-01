package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P001_Home;
import org.example.pages.P004_ProductDetails;
import org.example.pages.P005_Cart;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static org.example.StepDefs.Hooks.driver;

public class D005_Cart {
   P005_Cart cart =new P005_Cart();
   P004_ProductDetails product = new P004_ProductDetails();
   P001_Home home =new P001_Home();
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));;
    Faker fake = new Faker();
    SoftAssert soft = new SoftAssert();




    @Then("Ensure the quantity displayed in the bag is two")
    public void ensureTheQuantityDisplayedInTheBagIsTwo() {
       String cartCount = cart.productCount.getText();
        soft.assertEquals(cartCount,"2","not correct number of items");
    }

    @When("Add a random product to the bag")
    public void addARandomProductToTheBag() throws InterruptedException {
        home.cookesbutton.click();
        int i = fake.number().numberBetween(1,12);
        By cartIcon = home.addRandomProductToCart(i);
        Hooks.driver.findElement(cartIcon).click();
        Thread.sleep(1500);
        home.goToPageFromHome.click();
    }

    @And("Go to checkout & fill billing address fields")
    public void goToCheckoutFillBillingAddressFields() {
        cart.CheckoutButton.click();
        cart.fullName.sendKeys(fake.name().fullName());
        Select governement = new Select(cart.selectGovernement);
        governement.selectByValue("1669");
        wait.until(ExpectedConditions.visibilityOf(cart.selectArea));
        Select city =new Select(cart.selectArea);
        city.selectByValue("1633");
        cart.addressEmail.sendKeys(fake.internet().emailAddress());
        cart.addressPhoneNum.sendKeys("01010956686");
        cart.address.sendKeys(fake.address().fullAddress());
        cart.buildingNum.sendKeys(fake.address().buildingNumber());
        cart.continueCheckout.click();
        cart.nextContinueButton.click();
        Alert alert = driver.switchTo().alert();
        alert.dismiss();

    }


    @And("Choose payment method & place order")
    public void choosePaymentMethodPlaceOrder() {
        cart.paymentWay.click();
        wait.until(ExpectedConditions.visibilityOf(cart.placeOrder));
        cart.placeOrder.click();
        wait.until(ExpectedConditions.visibilityOf(cart.sendOtp));
        cart.sendOtp.click();
    }

    @Then("Ensure OTP message displayed")
    public void ensureOTPMessageDisplayed() {
        soft.assertTrue(cart.optMsg.isDisplayed(),"not displayed");
    }
}
