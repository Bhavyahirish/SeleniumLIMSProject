package tests;

import org.testng.Assert;
import org.testng.annotations.*;

import base.BaseTest;
import listeners.TestListener;
import pages.LoginPage;
import utilities.ConfigReader;

@Listeners(TestListener.class)

public class LoginTest extends BaseTest {

    @Test

    public void verifyLogin() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        String actualUrl = login.login(
                config.getUsername(),
                config.getPassword());
        
        Assert.assertEquals(actualUrl, "https://testdims.datagainservices.com/Manage/CourtDocket", "Login Not Successful : Invalid Id or Username");
    }
}