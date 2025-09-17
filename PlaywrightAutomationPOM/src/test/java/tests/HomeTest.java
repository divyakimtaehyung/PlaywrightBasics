package tests;

import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;

public class HomeTest extends BaseTest {

    @Test
    public void testHomePage() {
        HomePage homePage = new HomePage(page);
        homePage.performActions();
        page.waitForTimeout(2000);
        System.out.println("Test executed!");
    }
}