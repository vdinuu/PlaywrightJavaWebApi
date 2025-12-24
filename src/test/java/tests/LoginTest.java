package tests;/*
 * @created 23/12/2025 - 9:50 AM
 * @author Dinu
 */

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest{

    @Test
    public void validateLoginTest(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("Admin", "admin123");
//        String url = page.url();
        Assert.assertTrue(page.url().contains("dashboard/index"));
    }
}
