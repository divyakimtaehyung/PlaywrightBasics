package utils;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected Properties prop;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        loadProperties();
        String browserType = prop.getProperty("browser");
        if ("chromium".equalsIgnoreCase(browserType)) {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        } else if ("firefox".equalsIgnoreCase(browserType)) {
            browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        } else if ("webkit".equalsIgnoreCase(browserType)) {
            browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
        context = browser.newContext();
        page = context.newPage();
        page.navigate(prop.getProperty("baseUrl"));
    }

    public void loadProperties() {
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("resources/config.properties");
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public void teardown() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}