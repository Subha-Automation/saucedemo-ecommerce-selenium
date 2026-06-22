package com.subha.automation.tests;

import org.testng.annotations.Test;

import com.subha.automation.base.BaseTest;
import com.subha.automation.pages.LoginPage;

public class LoginValidation extends BaseTest {
	
	@Test
    public void invalidInputTest() {
		
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openSite();
        loginPage.login("dddd", "secret");
    }
	
	@Test
    public void errorMessageValidation(){
		
        LoginPage loginPage = new LoginPage(driver);
        loginPage.errorMessage();
    }
}
