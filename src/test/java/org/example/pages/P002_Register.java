package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P002_Register {
    public P002_Register(){
        PageFactory.initElements(Hooks.driver,this);
    }
    @FindBy(xpath = "//*[@id=\"wrap-close-button-1454703513202\"]")
    public WebElement closeA3lan;
    @FindBy(xpath = "//*[@classname=\"ins-notification-content ins-notification-content-3138\"]")
    public WebElement a3lan;
    @FindBy(xpath = "//*[@id=\"first-name\"]")
    public WebElement firstName;
    @FindBy(xpath = "//*[@id=\"last-name\"]")
    public WebElement lastName;
    @FindBy(xpath = "//*[@id=\"email\"]")
    public WebElement email;
    @FindBy(xpath = "//*[@id=\"password\"]")
    public WebElement password;
    @FindBy(xpath = "//*[@id=\"privacy-policy-checkbox\"]")
    public WebElement checkBox;
    @FindBy(xpath = "//*[@data-testid=\"sign-up-create-account\"]")
    public WebElement createAccountButton;
    @FindBy(xpath = "//*[@class=\"grid_gridLeft__0Kzru\"]//h1")
    public WebElement assertRegisterPage;
    @FindBy(xpath = "//*[@id=\"onetrust-accept-btn-handler\"]")
    public WebElement removeCookies;
    @FindBy(xpath = "//*[@class=\"card_content__10S6h\"]/h1")
    public WebElement assertRegisterationDone;
}
