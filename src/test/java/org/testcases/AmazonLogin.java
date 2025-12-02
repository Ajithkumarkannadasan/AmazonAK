package org.testcases;


import org.base.BaseClass;
import org.config.Configurations;
import org.locators.AmazonLocators;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.utilities.WebDriverUtils;

import static org.base.BaseClass.driver;



public class AmazonLogin extends BaseClass {

    @BeforeTest
    public void openApp(){
        // Launch browser + open URL
        BaseClass.openApplication();

        // Create utils object with same driver
        WebDriverUtils utils = new WebDriverUtils(driver);

    }

    @Test
    public void login() throws InterruptedException {
        WebDriverUtils login = new WebDriverUtils(driver);
        login.clickIfPresent(AmazonLocators.Continue_Shopping, "Continue_Shopping");
        login.clickIfPresent(AmazonLocators.Account_Lists,"Account & Lists");
        login.clickIfPresent(AmazonLocators.Your_Account,"Your Account");
        login.clickIfPresent(AmazonLocators.firstSignin,"Sign-in");
        login.sendKeysIfpresent(AmazonLocators.Email, Configurations.userName, "Email");
        login.pressEnter(AmazonLocators.Email);
        login.sendKeysIfpresent(AmazonLocators.Password,Configurations.password,"Password");
        login.pressEnter(AmazonLocators.Password);
        login.click(AmazonLocators.whatsapp);
        login.click(AmazonLocators.Sendotp);
        login.sleep(15);
        login.click(AmazonLocators.signin);
        login.click(AmazonLocators.chlocdismis);
        login.click(AmazonLocators.homePage);
    }

    }











