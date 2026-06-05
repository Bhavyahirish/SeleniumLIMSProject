package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "Email")
    WebElement txtEmail;
    
    @FindBy(xpath = "//input[@id='btnNext']")
    WebElement next;

    @FindBy(name = "Password")
    WebElement txtPassword;

    @FindBy(xpath = "//input[@value='Log in']")
    WebElement btnLogin;

    public String login(String email,
                      String password) {

        txtEmail.sendKeys(email);
        
        next.click();

        txtPassword.sendKeys(password);

        btnLogin.click();
        
        String actualUrl = driver.getCurrentUrl();
        return actualUrl;
    }
}