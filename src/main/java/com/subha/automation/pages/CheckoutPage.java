package com.subha.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CheckoutPage {
	
    WebDriver driver;
    
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By zipCode = By.xpath("//input[@placeholder='Zip/Postal Code']");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");
    By orderConfirmation = By.className("complete-header");
 //   By finishButton = By.id("finish");)

    String actualText;
    String expectedText = "Thank you for your order!";

	  public CheckoutPage(WebDriver driver) {
	        this.driver = driver;
	    }
	  
	  //Shipping Details
	  public void checkoutInfo() {
	    	 driver.findElement(firstName).sendKeys("Subha");
	    	 driver.findElement(lastName).sendKeys("K");
	    	 driver.findElement(zipCode).sendKeys("600001");
	    	 driver.findElement(continueButton).click();
	       }
	  
	  //Product Details  
	  public void checkoutOverview() {
	        
	  	    	 driver.findElement(finishButton).click();
	       }
	  
	  //Order Confirmation
	  public void checkoutComplete() {
	        
		  String actualText = driver.findElement(orderConfirmation).getText();
	      Assert.assertEquals(actualText, expectedText, "Text does not match!");
    }
	  
}
