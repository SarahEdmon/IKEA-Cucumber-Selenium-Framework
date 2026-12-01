package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P001_Home;
import org.example.pages.P004_ProductDetails;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class D001_Home {

    P001_Home home = new P001_Home();
    P004_ProductDetails product = new P004_ProductDetails();
    SoftAssert soft = new SoftAssert();
    Faker fake = new Faker();
    WebDriver driver;
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));


    @Given("click on login and signup button")
    public void clickOnLoginAndSignupButton() {
        home.loginIcon.click();

    }

    @And("click on create account button")
    public void clickOnCreateAccountButton() {
       wait.until(ExpectedConditions.visibilityOf(home.createAccButton));
        home.createAccButton.click();

    }

    @Given("website is opened")
    public void websiteIsOpened() {
        soft.assertTrue(home.homeassert.isDisplayed(),"not the home page");
    }

    @When("enter search key word and click on search button")
    public void enterSearchKeyWordAndClickOnSearchButton() {
         home.searchBar.sendKeys("table");
        wait.until(ExpectedConditions.visibilityOf(home.searchButton));
        home.searchButton.click();
    }

    @Then("all products related with search keyword")
    public void allProductsRelatedWithSearchKeyword() {
        soft.assertTrue(home.productstitle.getText().contains("table"),"the product is not related to search results ");

    }

    @When("click on random product from home page and Ensure the product details in the home page same as in the product page")
    public void clickOnRandomProductFromHomePageAndEnsureTheProductDetailsInTheHomePageSameAsInTheProductPage() {
        home.cookesbutton.click();
        int i = fake.number().numberBetween(1,12);
        By details = home.productDesc(i);
        String text = Hooks.driver.findElement(details).getText();
        By index = home.randomProduct(i);
        Hooks.driver.findElement(index).click();
        wait.until(ExpectedConditions.visibilityOf(product.productDetailsDesc));
        soft.assertEquals(product.productDetailsDesc,text,"not same details");

    }

    @Then("product details opened sucessfully")
    public void productDetailsOpenedSucessfully() {
        soft.assertTrue(home.assertProductDetails.isDisplayed(),"wrong page");
    }
}
