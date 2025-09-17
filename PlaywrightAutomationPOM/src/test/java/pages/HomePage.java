package pages;

import com.microsoft.playwright.Page;
import utils.PageActions;

public class HomePage {
    private PageActions actions;

    public HomePage(Page page) {
        this.actions = new PageActions(page);
    }

    public void performActions() {
        actions.type("#username", "testuser");
        actions.type("#password", "password");
        actions.click("#loginButton");
    }
}