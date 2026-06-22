package com.subha.automation.tests;

import com.subha.automation.pages.CartPage;
import com.subha.automation.pages.CheckoutPage;
import com.subha.automation.pages.LoginPage;
import com.subha.automation.pages.ProductsPage;
import com.subha.automation.base.BaseTest;

import org.testng.annotations.Test;

public class E2EOrderFlow extends BaseTest {

//    @Test
//    public void firstFlow() throws InterruptedException {
//    	
////        LoginPage loginPage = new LoginPage(driver);
////        ProductsPage productsPage = new ProductsPage(driver);
////        CartPage cartPage = new CartPage(driver);
////        CheckoutPage checkoutPage = new CheckoutPage(driver);
//        
////        loginPage.openSite();
////        loginPage.login("standard_user", "secret_sauce");
////        loginPage.verifyProductText();
////        loginPage.productList();
////        
////        productsPage.clickProduct();
////        productsPage.addToCart();
////        productsPage.removeFromCart();
////        productsPage.addToCart();
////        
////        cartPage.shoppingCart();
////        cartPage.goToCart();
////        cartPage.clickCheckouButton();
////       
////        checkoutPage.checkoutInfo();
////        checkoutPage.checkoutOverview();
////        checkoutPage.checkoutComplete();
//    }
//	@BeforeMethod
//	public void setup() {
//	    LoginPage loginPage = new LoginPage(driver);
//	    loginPage.openSite();
//	    loginPage.login("standard_user", "secret_sauce");
//	}
	
    @Test
    public void loginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openSite();
        loginPage.login("standard_user", "secret_sauce");
        loginPage.verifyProductText();
        loginPage.productList();
    }

    @Test(dependsOnMethods = "loginTest")
    public void productTest() {
        ProductsPage productsPage = new ProductsPage(driver);
        
        productsPage.clickProduct();
        productsPage.addToCart();
        productsPage.removeFromCart();
    }

    @Test(dependsOnMethods = "productTest")
    public void cartTest() {
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        productsPage.addToCart();
        cartPage.shoppingCart();
        cartPage.goToCart();
        cartPage.clickCheckouButton();
    }

    @Test(dependsOnMethods = "cartTest")
    public void checkoutTest() {
        
        CheckoutPage checkoutPage = new CheckoutPage(driver);

	    checkoutPage.checkoutInfo();
	    checkoutPage.checkoutOverview();
	    checkoutPage.checkoutComplete();
    }
}
