package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P006_Favourit {
    public P006_Favourit(){
        PageFactory.initElements(Hooks.driver,this);
    }
    @FindBy(xpath = "//*[@class=\"skapa-wrapper-prefix-price-module__name-decorator\"]")
    public WebElement assertFavouritProduct;
    @FindBy(xpath = "//*[@data-testid=\"more-button\"]")
    public WebElement FavouritProductSetting;
    @FindBy(xpath = "//*[@id=\"skapa-wrapper-prefix-listview-1\"]")
    public WebElement removeProduct;
    @FindBy(xpath = "//*[@class=\"skapa-wrapper-prefix-btn skapa-wrapper-prefix-btn--primary\"]")
    public WebElement finalRemove;
}
