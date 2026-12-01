package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P002_Register;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static org.example.StepDefs.Hooks.driver;

public class D002_Register {
    P002_Register register = new P002_Register();
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));;
    Faker fake = new Faker();
    SoftAssert soft = new SoftAssert();

    public class sharedData {
        public static String correctEmail;
        public static String correctPassword;
    }

    @When("enter first name and last name and email address and password and check privecy policy")
    public void enterFirstNameAndLastNameAndEmailAddressAndPasswordAndCheckPrivecyPolicy() {

       sharedData.correctEmail = fake.internet().safeEmailAddress();
        sharedData.correctPassword = "123Abc456@";

        soft.assertTrue(register.assertRegisterPage.isDisplayed(),"not correct page");
        wait.until(ExpectedConditions.visibilityOf(register.removeCookies));
        register.removeCookies.click();
        register.firstName.sendKeys(fake.name().fullName());
        register.lastName.sendKeys(fake.name().lastName());
        register.email.sendKeys(sharedData.correctEmail);
        register.password.sendKeys( sharedData.correctPassword);
        register.checkBox.click();

    }

    @And("click on create account button to register")
    public void clickOnCreateAccountButtonToRegister() {
        register.createAccountButton.click();
    }


    @Then("user is registered successfully")
    public void userIsRegisteredSuccessfully() {
        soft.assertTrue(register.assertRegisterationDone.isDisplayed(),"you are not registered");
    }
}
