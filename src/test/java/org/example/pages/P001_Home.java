package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P001_Home {
    public  P001_Home(){
        PageFactory.initElements(Hooks.driver,this);
    }
    @FindBy(xpath = "//*[@id=\"hnf-header-profile\"]")
    public WebElement loginIcon;
    @FindBy(xpath = "//*[@data-testid=\"create-account\"]")
    public WebElement createAccButton;
    @FindBy(xpath = "//*[@id=\"ikea-search-input\"]")
    public WebElement searchBar;
    @FindBy(xpath = "//*[@id=\"search-box__searchbutton\"]")
    public WebElement searchButton;
    @FindBy(xpath = "//*[@class=\"plp-product-list__products \"]//*[@class=\"plp-fragment-wrapper\"][2]//*[@class=\"plp-price-module__description\"]")
    public WebElement productstitle;
    @FindBy(xpath = "//*[@class=\"hnf-header__logo\"]")
    public WebElement homeassert;
    @FindBy(xpath = "//*[@id=\"pip-product-information-section-list-0\"]//*[@role=\"heading\"]")
    public WebElement assertProductDetails;
    @FindBy(xpath = "//*[@id=\"onetrust-accept-btn-handler\"]")
    public WebElement cookesbutton;
    public By randomProduct(int i) {
        return By.xpath("//*[@class=\"alfuttaim-product-shelf-carousel-slide\"]["+i+"]//*[@class=\"pip-price-module__information\"]");
    }
    public By productDesc(int i) {
        return By.xpath("//*[@class=\"alfuttaim-product-shelf-carousel-slide\"]["+i+"]//*[@class=\"pip-header-section__description-measurement\"]");
    }
    public By randomFavourit(int i) {
        return By.xpath("//*[@class=\"alfuttaim-product-shelf-carousel-slide\"]["+i+"]//*[@type=\"button\"][3]");
    }
    @FindBy(xpath = "//*[@role=\"alertdialog\"]//*[@class=\"skapa-mvagent-wrapper-prefix-toast__action\"]/*[@type=\"button\"]")
    public WebElement viewButton;

    public By addRandomProductToCart(int i) {
        return By.xpath("//*[@class=\"alfuttaim-product-shelf-carousel-slide\"]["+i+"]//*[@type=\"button\"][1]");
    }
    @FindBy(xpath = "//*[@role=\"alertdialog\"]//*[@type=\"button\"][1]")
    public WebElement goToPageFromHome;


}
