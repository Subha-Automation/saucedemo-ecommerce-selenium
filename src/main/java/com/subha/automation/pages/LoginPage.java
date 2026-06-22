package com.subha.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {

    WebDriver driver;
    String textInPLP ="";
    String actualError = "";
    String text="";
    String expectedError = "Epic sadface: Username and password do not match any user in this service";
    
    
    WebDriverWait wait;
    WebElement error;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");
    By textValidation = By.className("title");
//    By errorMessage = By.xpath("//h3[contains(text(),'Username and password do not match')]");

    // Actions
    public void openSite() {
        driver.get("https://www.saucedemo.com/");
    }

    //Login 
    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
    
    //Verify "Products" text
    public void verifyProductText() {
    	textInPLP = driver.findElement(textValidation).getText();
    	Assert.assertEquals(textInPLP, "Products");

    }
    
    //Verify the list of products
    public void productList()
    {
    List<WebElement> products = driver.findElements(By.className("inventory_item_name"));

    for(WebElement product : products) {
        text = product.getText();
        System.out.println(text);
        Assert.assertTrue(text.contains("S"));
    }
    }
    
    public void errorMessage() {

    	actualError = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
    	
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//
//        WebElement error = wait.until(
//            ExpectedConditions.presenceOfElementLocated(
//                By.xpath("//h3[@data-test='error']")
//            )
//        );
//
//        String actualError = error.getText();
        System.out.println(actualError);
    }

}