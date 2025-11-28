package pageobjectclasses;

import AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsAddToCart extends AbstractComponents {

    WebDriver driver;

    public ProductsAddToCart(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    By productsBy = By.cssSelector(".w-10");

    public List<WebElement> getProductsList(){
        waitForElementToAppear(productsBy);
        return products;
    }

    public void addPrpductsToCart(List<WebElement>products){
        for (WebElement product:products){
            WebElement button = product.findElement(By.cssSelector(".w-10"));
            button.click();
        }
    }


    
}
