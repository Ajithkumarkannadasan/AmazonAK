package org.utilities;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebDriverUtils {

    private static WebDriver driver;
    private static WebDriverWait wait;

   //Driver and wait is constructor, when ever we call WebDriverUtils class this constructor also will execute
   public WebDriverUtils(WebDriver driver){
       this.driver=driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
   }


    //if element is present, click on it
    public void clickIfPresent(By locator, String elementName) {
        if (!driver.findElements(locator).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            System.out.println("Click on "+elementName);
            System.out.println("Page title : "+driver.getTitle());
        }else {
            System.out.println(elementName + " is not present");
        }
    }

    //If text field is visible, sendkeys
    public void sendKeysIfpresent(By locator, String value, String elementName){
       if(!driver.findElements(locator).isEmpty()){
           wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(value);
           System.out.println("Value inserted :"+elementName);
           System.out.println("Page title : "+driver.getTitle());
       }else {
           System.out.println(value + " not present");
       }
    }

    //If field is visible after given input press enter
    public void pressEnter(By locator){
        if(!driver.findElements(locator).isEmpty()){
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(Keys.ENTER);
            System.out.println("Enter button clicked ");
        }else {
            System.out.println("Element not present");
        }
    }

    //If field is visible click on it
    public void click(By locator){
        if(!driver.findElements(locator).isEmpty()){
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
            System.out.println("Clicked on element ");
        }else {
            System.out.println(" Element not present");
        }
    }


    //Wait for 15 seconds for manual input
    public void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            System.out.println("Waited for " + seconds + " seconds");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
