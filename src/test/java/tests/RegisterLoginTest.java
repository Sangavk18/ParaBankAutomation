package tests;

import base.BaseTest;
import listeners.TestListener;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RegisterPage;
import utils.TestDataGenerator;

@Listeners(TestListener.class)

public class RegisterLoginTest extends BaseTest {

    @Test
    public void registerAndLoginTest(){

        String username=TestDataGenerator.generateUsername();
        String password="Password123";

        RegisterPage registerPage=new RegisterPage(driver);
        registerPage.registerUser(username,password);

        Assert.assertTrue(driver.getPageSource().contains("Welcome"));

        driver.findElement(By.linkText("Log Out")).click();

        LoginPage loginPage=new LoginPage(driver);
        loginPage.login(username,password);

        Assert.assertTrue(driver.getPageSource().contains("Accounts Overview"));
    }
}