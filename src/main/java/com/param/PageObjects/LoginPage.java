package com.param.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    By emailBox = By.name("username");
    By passwordBox = By.name("password");
    By loginButton = By.id("btnLogin");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public HomePage login(String email,String password) {
        sendKeys(emailBox, email);
        sendKeys(passwordBox, password);
        click(loginButton);
        return new HomePage(driver,wait);
    }

}