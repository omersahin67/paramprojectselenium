package com.param.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

public class HomePage extends BasePage {

    By myAccountButton = By.id("myAccount");
    By loginButton = By.id("login");
    By searchBox = By.cssSelector("input[data-test-id='search-bar-input']");




    public HomePage(WebDriver driver, WebDriverWait wait) {super(driver, wait);}

    public LoginPage clickLoginButton() {
        click(myAccountButton);
        click(loginButton);
        return new LoginPage(driver,wait);
    }

    public SearchResultPage search(String searchText) {

        WebElement searchInput = findElement(searchBox);


        Actions actions = new Actions(driver);
        actions.moveToElement(searchInput).click().build().perform();


        try { Thread.sleep(500); } catch (InterruptedException e) {}


        searchInput = findElement(searchBox);
        searchInput.sendKeys(searchText);
        searchInput.sendKeys(Keys.ENTER);

        return new SearchResultPage(driver, wait);
    }


}
