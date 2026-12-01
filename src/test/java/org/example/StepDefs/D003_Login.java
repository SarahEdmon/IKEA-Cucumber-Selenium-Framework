package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P003_Login;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static org.example.StepDefs.Hooks.driver;

public class D003_Login {
    P003_Login login = new P003_Login();
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));;
    Faker fake = new Faker();
    SoftAssert soft = new SoftAssert();


    @When("enter email and password")
    public void enterEmailAndPassword() {
        login.email.sendKeys(D002_Register.sharedData.correctEmail);
        login.password.sendKeys(D002_Register.sharedData.correctPassword);
    }

    @And("click on login button")
    public void clickOnLoginButton() {
        login.loginButton.click();
    }

    @Then("user logged in successfully")
    public void userLoggedInSuccessfully() {
        soft.assertTrue(login.assertLoggin.isDisplayed(),"not logged in");
    }
}
