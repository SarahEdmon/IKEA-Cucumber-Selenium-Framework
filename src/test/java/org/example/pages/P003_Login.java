package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P003_Login {
    public P003_Login(){
        PageFactory.initElements(Hooks.driver,this);
    }
    @FindBy(xpath = "//*[@id=\"login-email\"]")
    public WebElement email;
    @FindBy(xpath = "//*[@id=\"login-password\"]")
    public WebElement password;
    @FindBy(xpath = "//*[@data-testid=\"login\"]/*[@class=\"skapa-mvagent-wrapper-prefix-btn__inner\"]")
    public WebElement loginButton;
    @FindBy(xpath = "//*[@class=\"skapa-mvagent-wrapper-prefix-toast__text\"]")
    public WebElement assertLoggin;


}
