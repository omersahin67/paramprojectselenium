package com.param.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Set;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

public class SearchResultPage extends BasePage {

    By firstProductCardTitle = By.id("product-title-1-1");
    By filterMonster = By.cssSelector("input[value='monster']");
    By monsterProductTitle = By.cssSelector("h2[data-test-id='title-1']");
    By monsterAddtoCart = By.cssSelector("[data-test-id='final-price-1']");
    By addCart = By.cssSelector("[data-test-id='variant-add-to-cart-button']");
    By gotoCart = By.id("shoppingCart");
    public SearchResultPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String getProductName() {

        return findElement(firstProductCardTitle).getText();
    }

    public String filterComputer() {
        click(filterMonster);
        driver.navigate().refresh();
        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
        return findElement(monsterProductTitle).getText();
    }

    public CartPage addToCart() {
        click(monsterAddtoCart);
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

            WebElement modalButton = shortWait.until(ExpectedConditions.visibilityOfElementLocated(addCart));

            modalButton.click();

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        } catch (TimeoutException e) {
            System.out.println("Modal açılmadı");
        }

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        shortWait.until(ExpectedConditions.visibilityOfElementLocated(gotoCart));
        click(gotoCart);
        return new CartPage(driver, wait);
    }


}