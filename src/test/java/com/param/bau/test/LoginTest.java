package com.param.bau.test;

import com.param.PageObjects.HomePage;
import com.param.PageObjects.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void  successfulLoginTest() {

        HomePage homePage = new HomePage(getDriver(), getWait());

        LoginPage loginPage = homePage.clickLoginButton();

        homePage = loginPage.login("user@gmail.com","123456");

    }
}
