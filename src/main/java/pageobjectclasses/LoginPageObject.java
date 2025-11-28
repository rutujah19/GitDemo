package pageobjectclasses;

import AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObject extends AbstractComponents {

    WebDriver driver;

    public LoginPageObject(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "userEmail")
    WebElement useremail;

    @FindBy(id="userPassword")
    WebElement password;

    @FindBy(id="login")
    WebElement loginbtn;

    public void loginApplication(String email, String passwordele){

        useremail.sendKeys(email);
        password.sendKeys(passwordele);
        loginbtn.click();

    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client");
    }

}
