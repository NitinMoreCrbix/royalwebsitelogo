package tests;



import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTest extends BaseTest {

    @Test
    public void verifyLogoTest() {

        HomePage home = new HomePage(driver);

        // 1. Verify logo visible
        Assert.assertTrue(home.isLogoDisplayed(), "Logo not visible");

        // 2. Click logo
        home.clickLogo();

        // 3. Verify redirection (basic check)
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("home") || url.contains("index"),
                "Logo not redirecting properly");
    }
}