package com.subha.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
   
    public WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
           

    ChromeOptions options = new ChromeOptions();
    options.addArguments("--incognito");
    driver = new ChromeDriver(options);
    driver.manage().window().maximize();
    
//    LoginPage loginPage = new LoginPage(driver);
//    loginPage.openSite();
//    loginPage.login("standard_user", "secret_sauce");
    }
    
    @AfterClass
    public void teardown() {
      //  driver.quit();
    }

}
