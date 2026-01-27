package pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;

@DefaultUrl("https://www.udemy.com/")
public class UdemyLoginPage extends PageObject {


    @FindBy(xpath = "//*[@id='email--1']")
    public WebElement userTbx;

    @FindBy(xpath = "//*[@id='id_password']")
    public WebElement passwordTbx;

    @FindBy(xpath = "//*[@id='submit-id-submit']")
    public WebElement logInBtn;


}