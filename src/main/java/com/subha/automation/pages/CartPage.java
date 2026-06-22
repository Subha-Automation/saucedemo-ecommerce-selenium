package com.subha.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage {

	    WebDriver driver;
	    WebDriverWait wait;
	    WebElement checkoutBtn;

	    
	    By checkoutButton = By.id("checkout");
	    By shoppingCartIcon = By.className("shopping_cart_link");
	 
	        
	    
	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    public void shoppingCart() {
	        
	    	 driver.findElement(shoppingCartIcon).click();
	    
	       }

	    // Cart Page - Checkout button validation
	    public void goToCart() {
	        //   driver.findElement(addProductToCart).click();
	       	wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	       	checkoutBtn = wait.until(
	       	    ExpectedConditions.visibilityOfElementLocated(checkoutButton)
	       	);

	       	Assert.assertTrue(checkoutBtn.isDisplayed(), 
	       	                 "Checkout button not visible");
	       }
	    
	    public void clickCheckouButton() {
	        
	    	 driver.findElement(checkoutButton).click();
	    
	       }
	    
}
