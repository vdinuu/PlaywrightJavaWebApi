package pages;/*
 * @created 23/12/2025 - 9:31 AM
 * @author Dinu
 */

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page){
        this.page = page;
    }
}
