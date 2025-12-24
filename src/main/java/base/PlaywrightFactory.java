package base;/*
 * @created 23/12/2025 - 9:13 AM
 * @author Dinu
 */

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static ThreadLocal<Page> page = new ThreadLocal<Page>();

    public static Page initBrowser(String browserName){
        Playwright playwright = Playwright.create();
        Browser browser;
        browser = switch (browserName.toLowerCase()){
            case "firefox"-> playwright.firefox().launch();
            case "chrome" -> playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
            default -> throw new IllegalStateException("Unexpected value: " + browserName.toLowerCase());
        };
        BrowserContext context = browser.newContext();
        Page newPage = context.newPage();
        page.set(newPage);
        return newPage;
    }

    public static Page getPage(){
        return page.get();
    }
}
