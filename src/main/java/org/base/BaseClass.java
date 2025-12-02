package org.base;

import org.config.Configurations;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
    public static WebDriver driver;

    public static void launchBrowser(String url) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url); //take URL from config
    }

    //Launch browser and open url
    public static void openApplication(){
        BaseClass.launchBrowser(Configurations.url);
    }

    public static void quitBrowser() {
        driver.quit();
    }
}

