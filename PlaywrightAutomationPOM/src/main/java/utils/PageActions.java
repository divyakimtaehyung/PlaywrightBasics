package utils;

import com.microsoft.playwright.*;

public class PageActions {
    private Page page;

    public PageActions(Page page) {
        this.page = page;
    }

    public void click(String locator) {
        page.click(locator);
    }

    public void type(String locator, String text) {
        page.fill(locator, text);
    }

    public void selectDropdown(String locator, String value) {
        page.selectOption(locator, value);
    }

    public void scrollTo(String locator) {
        page.evalOnSelector(locator, "element => element.scrollIntoView()");
    }

    public void takeScreenshot(String path) {
        page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get(path)));
    }

    public void handleAlert() {
        page.onDialog(dialog -> {
            dialog.accept();
        });
    }

    public void handleFrames(String frameName, Runnable action) {
        Frame frame = page.frame(frameName);
        if (frame != null) {
            action.run();
        }
    }

    public void waitForSelector(String locator) {
        page.waitForSelector(locator);
    }

    public void assertContains(String locator, String expectedText) {
        String text = page.textContent(locator);
        if (!text.contains(expectedText)) {
            throw new AssertionError("Expected text not found!");
        }
    }

    public void switchToPopup(Runnable action) {
        page.oncePopup(popup -> action.run());
    }

    public void switchWindow(int index) {
        BrowserContext context = page.context();
        Page newPage = context.pages().get(index);
        page = newPage;
    }
}