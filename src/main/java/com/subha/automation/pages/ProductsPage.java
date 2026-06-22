package com.subha.automation.pages;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
//import org.testng.Assert;

public class ProductsPage {

    WebDriver driver;
    String textInPDP = "";

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    By productOnesie = By.xpath("//div[text()='Sauce Labs Onesie']");
    By backToProducts = By.id("back-to-products");
    By firstProduct = By.id("add-to-cart-sauce-labs-backpack");
    By secondProduct = By.id("add-to-cart-sauce-labs-bike-light");
    By shoppingCart = By.className("shopping_cart_badge");
    
    By removedFirstProduct = By.id("remove-sauce-labs-backpack");
    By removeSecondProduct = By.id("remove-sauce-labs-bike-light");

    // Click a product
    public void clickProduct() {
        driver.findElement(productOnesie).click();
        textInPDP = driver.findElement(backToProducts).getText();
    	System.out.println(textInPDP);
    	driver.findElement(backToProducts).click();
    //	Assert.assertEquals(textInPDP, "Products");
    }
    
    //Add product to cart
    public void addToCart() {
     //   driver.findElement(addProductToCart).click();
    	driver.findElement(firstProduct).click();
    	driver.findElement(secondProduct).click();
        String count = driver.findElement(shoppingCart).getText();
        Assert.assertEquals(count, "2");
     	System.out.println(count);
     	
    }
    //Remove product from cart
    public void removeFromCart() {
        driver.findElement(removedFirstProduct).click();
    	driver.findElement(removeSecondProduct).click();
//        String count = driver.findElement(shoppingCart).getText();
//        Assert.assertEquals(count, "0");
//     	System.out.println(count);
//    	List<WebElement> cartBadge = driver.findElements(By.className("shopping_cart_badge"));
//    	if(cartBadge.size() == 0) {
//    	    System.out.println("Cart is empty ✅");
//    	}
    	List<WebElement> cartBadge = driver.findElements(shoppingCart);
    	Assert.assertTrue(cartBadge.size() == 0);
    }

}