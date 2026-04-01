package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By logo = By.xpath("//img[contains(@src,'logo')]");

    public boolean isLogoDisplayed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement logoElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(logo)
        );

        return logoElement.isDisplayed();
    }

    public void clickLogo() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement logoElement = wait.until(
                ExpectedConditions.elementToBeClickable(logo)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", logoElement);
    }

    public WebElement getLogoElement() {
        return driver.findElement(logo);
    }
}