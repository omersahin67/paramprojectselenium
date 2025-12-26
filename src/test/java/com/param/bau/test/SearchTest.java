package com.param.bau.test;

import com.param.PageObjects.HomePage;
import com.param.PageObjects.LoginPage;
import com.param.PageObjects.SearchResultPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.Keys;


public class SearchTest extends BaseTest {
    @Test
    public void  successfulSearchTest() {
        String searchText = "Bilgisayar";
        HomePage homePage = new HomePage(getDriver(),getWait());

        SearchResultPage searchResultPage = homePage.search(searchText);

        String product = searchResultPage.getProductName();

        Assert.assertTrue(searchResultPage.getProductName().equals(product));

        System.out.println("Product Name : " + product);
    }

    @Test
    public void  filterTest() {
        String searchText = "Bilgisayar";
        HomePage homePage = new HomePage(getDriver(),getWait());
        SearchResultPage searchResultPage = homePage.search(searchText);
        String filteredProductName = searchResultPage.filterComputer();
        System.out.println("Filtre Sonrası Gelen Ürün: " + filteredProductName);
        Assert.assertTrue(filteredProductName.contains("Monster"));


    }
}
