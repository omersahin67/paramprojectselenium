package com.param.bau.test;
import com.param.PageObjects.CartPage;
import com.param.PageObjects.HomePage;
import com.param.PageObjects.LoginPage;
import com.param.PageObjects.SearchResultPage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;

public class AddtoCartTest extends BaseTest{

    @Test
    public void AddtoCartTest() {
        String searchText = "Bilgisayar";

        HomePage homePage = new HomePage(getDriver(), getWait());
        SearchResultPage searchResultPage = homePage.search(searchText);


        searchResultPage.filterComputer();

        System.out.println("Filtreleme yapıldı, şimdi ürün sepete ekleniyor...");


        CartPage cartPage = searchResultPage.addToCart();

        cartPage.islemleriTamamla();

    }

    @Test
    public void RemoveFromCartTest() {
        String searchText = "Bilgisayar";


        HomePage homePage = new HomePage(getDriver(), getWait());
        SearchResultPage searchResultPage = homePage.search(searchText);


        searchResultPage.filterComputer();

        System.out.println("Filtreleme yapıldı, şimdi ürün sepete ekleniyor...");

        CartPage cartPage = searchResultPage.addToCart();

        cartPage.islemleriTamamla();
        cartPage.islemleriSil();
    }
}
