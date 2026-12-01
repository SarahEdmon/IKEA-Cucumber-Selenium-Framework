package org.example.pages;

import org.example.StepDefs.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P005_Cart {
    public P005_Cart(){
        PageFactory.initElements(Hooks.driver,this);
    }
    @FindBy(xpath = "//*[@id=\"tab-products\"]//*[@class=\"hnf-carousel-slide\"][6]")
    public WebElement category;
    @FindBy(xpath = "//*[@href=\"https://www.ikea.com/eg/en/cat/lamps-li002/\"]")
    public WebElement subcategory;
    public By RandomProductToCart(int i) {
        return By.xpath("//*[@class=\"plp-product-list__products \"]//*[@class=\"plp-fragment-wrapper\"]["+i+"]//*[@class=\"plp-button-container\"]/*[@type=\"button\"][1]");
    }
    public By RandomProductDetails(int i) {
        return By.xpath("//*[@class=\"plp-product-list__products \"]//*[@class=\"plp-fragment-wrapper\"]["+i+"]//*[@class=\"notranslate plp-price-module__product-name\"]");
    }

    @FindBy(xpath = "//*[@data-testid=\"cart-item-quantity-stepper\"]")
    public WebElement productCount;
    @FindBy(xpath = "//*[@data-testid=\"summary-checkout-button\"]")
    public WebElement CheckoutButton;
    @FindBy(xpath = "//*[@id=\"NewAddress_FirstName\"][1]")
    public WebElement fullName;
    @FindBy(xpath = "//*[@id=\"NewAddress_AreaId\"]")
    public WebElement selectGovernement;
    @FindBy(xpath = "//*[@id=\"NewAddress_CityAreaId\"]")
    public WebElement selectArea;
    @FindBy(xpath = "//*[@id=\"NewAddress_Email\"][1]")
    public WebElement addressEmail;
    @FindBy(xpath = "//*[@data-val-required=\"Phone no. is required\"]")
    public WebElement addressPhoneNum;
    @FindBy(xpath = "//*[@id=\"NewAddress_Address1\"][1]")
    public WebElement address;
    @FindBy(xpath = "//*[@id=\"NewAddress_Address2\"][1]")
    public WebElement buildingNum;
    @FindBy(xpath = "//*[@id=\"billingSubmitButton\"]")
    public WebElement continueCheckout;
    @FindBy(xpath = "//*[@id=\"deliveryAndAssemblyContinue\"]")
    public WebElement nextContinueButton;
    @FindBy(xpath = "//*[@id=\"payment-load\"]/div[7]//*[@class=\"row\"][8]//*[@class=\"checkmark\"]")
    public WebElement paymentWay;
    @FindBy(xpath = "//*[@onclick=\"onCashOnDeliveryPay()\"]")
    public WebElement placeOrder;
    @FindBy(xpath = "//*[@onclick=\"generateOTP()\"]")
    public WebElement sendOtp;
    @FindBy(xpath = "//*[@id=\"confirmCodOtp\"]//*[@class=\"otperrorMessage\"]")
    public WebElement optMsg;
}
