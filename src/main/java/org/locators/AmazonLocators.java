package org.locators;

import org.openqa.selenium.By;


public class AmazonLocators {
    public static final By Continue_Shopping = By.xpath("//button[text()='Continue shopping']");
    public static final By Your_Account = By.xpath("//a[contains(text(),'Your Account')]");
    public static final By firstSignin = By.xpath("//span[contains(text(),'sign in')]");
    public static final By Account_Lists = By.xpath("//span[contains(text(),'Account & List')]");
    public static final By Email = By.id("ap_email_login");
    public static final By Password = By.id("ap_password");
    public static final By whatsapp= By.xpath("//span[contains(text(),'WhatsApp')]//parent::label//input");
    public static final By Sendotp =By.id("auth-send-code");
    public static final By signin = By.id("auth-signin-button");
    public static final By chlocdismis = By.xpath("//span[contains(@class,'glow-toaster-button-dismiss')]//input[@type='submit']");
    public static final By homePage = By.xpath("//a[@id='nav-logo-sprites']");




}