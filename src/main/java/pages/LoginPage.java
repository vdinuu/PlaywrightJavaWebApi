package pages;/*
 * @created 23/12/2025 - 9:32 AM
 * @author Dinu
 */

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage{

    protected Locator username = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username"));
    private Locator password = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
    private Locator loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    public LoginPage(Page page) {
        super(page);
    }
    public void login(String userName, String pwd){
        username.fill(userName);
        password.fill(pwd);
        loginButton.click();
        page.waitForURL("**/index");
    }
}
