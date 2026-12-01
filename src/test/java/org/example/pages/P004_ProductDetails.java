package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P004_ProductDetails {
    public P004_ProductDetails(){
        PageFactory.initElements(Hooks.driver,this);
    }
  @FindBy(xpath = "//*[@class=\"pip-link-button pip-header-section__description-measurement\"]")
    public WebElement productDetailsDesc;
    @FindBy(xpath = "//*[@id=\"pip-buy-module-content\"]//*[@class=\"pip-buy-module__buttons\"]")
    public WebElement addtobaglocator;
    @FindBy(xpath = "//*[@role=\"dialog\"]//*[@class=\"rec-btn rec-btn--primary\"]")
    public WebElement goToBagPage;
}
