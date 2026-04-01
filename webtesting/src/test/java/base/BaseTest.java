package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

   public WebDriver driver;

    @BeforeMethod
    public void Setup(){
        driver = new ChromeDriver();
        driver.get("https://royalmultiproductswebsite.vercel.app/");
    }

    @AfterMethod
    public void teatDown(){
        driver.quit();
    }
}
