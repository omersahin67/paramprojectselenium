package com.param.PageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;


public class CartPage extends BasePage {

    By urunuArttir = By.cssSelector("[aria-label='Ürünü Arttır']");
    By urunleriSil = By.className("basket_delete_1U-UX");
    By tumunuSil = By.cssSelector("[kind='default']");
    By urunEkle = By.cssSelector("[data-test-id='campaign']");
    By urunEkleButton = By.cssSelector("[data-test-id='product-info-button']");

    public CartPage(WebDriver driver, WebDriverWait wait) { super(driver, wait); }


    public void islemleriTamamla () {
        findElement(urunuArttir);
        click(urunuArttir);
    }

    public void islemleriSil() {
        findElement(urunleriSil);
        click(urunleriSil);
        findElement(tumunuSil);
        click(tumunuSil);
    }
}
