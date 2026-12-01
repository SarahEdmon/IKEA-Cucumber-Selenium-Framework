package org.example.StepDefs;

import com.github.javafaker.Faker;
import org.example.pages.P001_Home;
import org.example.pages.P006_Favourit;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class D006_Favourit {

    P001_Home home = new P001_Home();
    P006_Favourit fav = new P006_Favourit();
    SoftAssert soft = new SoftAssert();
    Faker fake = new Faker();
    WebDriver driver;
    protected WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

    @When("Add a random product to the favorite and  Click on View button to open the Favorite page")
    public void AddARandomProductToTheFavoriteAndClickOnViewButtonToOpenTheFavoritePage() {
        home.cookesbutton.click();
        int i = fake.number().numberBetween(1,12);
        By favourit = home.randomFavourit(i);
        Hooks.driver.findElement(favourit).click();
        wait.until(ExpectedConditions.visibilityOf(home.viewButton));
        home.viewButton.click();

    }

    @Then("Ensure the product displayed")
    public void ensureTheProductDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(fav.assertFavouritProduct));
        soft.assertTrue(fav.assertFavouritProduct.isDisplayed(),"not displayed");
    }

    @And("Remove the product from the favorite page")
    public void removeTheProductFromTheFavoritePage() {
        fav.FavouritProductSetting.click();
        wait.until(ExpectedConditions.visibilityOf(fav.removeProduct));
        fav.removeProduct.click();
        fav.finalRemove.click();
    }
}
