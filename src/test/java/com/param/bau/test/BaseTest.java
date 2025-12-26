package com.param.bau.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.Keys;

public class BaseTest {
    static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    static ThreadLocal<WebDriverWait> wait = new ThreadLocal<>();
    public static WebDriver getDriver() {
        return driver.get();
    }
   public static WebDriverWait getWait() {
        return wait.get();
   }


   @BeforeMethod
    void startUp() {
        driver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
        getDriver().get("https://www.hepsiburada.com");
        wait.set(new WebDriverWait(getDriver(), Duration.ofSeconds(3)));
    }

    @AfterMethod
    void tearDown() {


    }


}
