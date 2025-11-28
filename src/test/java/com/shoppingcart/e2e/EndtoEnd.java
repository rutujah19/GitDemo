package com.shoppingcart.e2e;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobjectclasses.LoginPageObject;

import java.time.Duration;
import java.util.List;

public class EndtoEnd {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/client");
        LoginPageObject loginpage = new LoginPageObject(driver);
        driver.findElement(By.id("userEmail")).sendKeys("rutu@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rutu@123");
        driver.findElement(By.id("login")).click();
        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
       // List<WebElement> addToCartButtons = driver.findElements(By.cssSelector(".w-10"));
        for (WebElement product:products){
           WebElement button = product.findElement(By.cssSelector(".w-10"));
           button.click();
           wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));
           Thread.sleep(2000);


            }
        //
        driver.findElement(By.cssSelector("[routerlink=\"/dashboard/cart\"]")).click();

        List<WebElement> cartProducts = driver.findElements(By.cssSelector("div[class=\"cart\"] h3"));

        for (WebElement cartprod : cartProducts){
            if (cartprod.getText().equalsIgnoreCase("zara coat 3")){
                System.out.println("zara coat 3 is in the cart");
                Assert.assertTrue(true);
            }


        }
        WebElement checkOutButton = driver.findElement(By.xpath("//button[contains(text(),'Checkout')]"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", checkOutButton );

        wait.until(ExpectedConditions.elementToBeClickable(checkOutButton));
        Thread.sleep(3000);
        checkOutButton.click();

        Actions a = new Actions(driver);
        a.sendKeys(driver.findElement(By.cssSelector("[placeholder=\"Select Country\"]")), "india").perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        driver.findElement(By.xpath("//section/button[2]")).click();
        driver.findElement(By.cssSelector(".action__submit")).click();

        String confimationgMsg = driver.findElement(By.cssSelector(".hero-primary")).getText();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
       Assert.assertTrue(confimationgMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


        }
    }

