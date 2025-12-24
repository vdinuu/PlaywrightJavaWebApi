package tests;/*
 * @created 23/12/2025 - 9:51 AM
 * @author Dinu
 */

import base.PlaywrightFactory;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigManager;

public class BaseTest {
    protected Page page;

    @BeforeMethod
    public void setup(){
        page = PlaywrightFactory.initBrowser(ConfigManager.get("browser"));
        page.navigate(ConfigManager.get("url"));
    }

    @AfterMethod
    public void tearDown(){
        PlaywrightFactory.getPage().close();
    }
}
