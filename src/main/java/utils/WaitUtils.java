package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {

    //Locators
    private static By loader = By.xpath("//div[contains(@class,'oxd-form-loader')]");

    // Waiting Times
    private static final Duration TIMEOUT1 = Duration.ofSeconds(ConfigReader.getLong("explicit.wait1"));
    private static final Duration TIMEOUT2 = Duration.ofSeconds(ConfigReader.getLong("explicit.wait2"));
    private static final Duration TIMEOUT3 = Duration.ofSeconds(ConfigReader.getLong("explicit.wait3"));

    // ---------- waits ----------
    public static WebElement waitForVisible(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT3);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void waitForClickable(WebDriver driver, By locator) {
        new WebDriverWait(driver, TIMEOUT2)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForAnyOf(WebDriver driver, By... locators) {
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT1);
        wait.until(d -> {
            for (By locator : locators) {
                if (driver.findElements(locator).size() > 0) {
                    return true;
                }
            }
            return false;
        });
    }

    public static void clearAndType(WebDriver driver, By locator, String value) {
        sendKeys(driver, locator, value);
    }


    public static void waitForLoaderToDisappear(WebDriver driver) {
        new WebDriverWait(driver, TIMEOUT2)
                .until(ExpectedConditions.invisibilityOfElementLocated(loader));
    }

    // ---------- actions ----------
    public static void click(WebDriver driver, By locator) {
        waitForClickable(driver, locator);
        driver.findElement(locator).click();
    }

    public static void sendKeys(WebDriver driver, By locator, String text) {
        WebElement el = waitForVisible(driver, locator);
        el.clear();

        click(driver,locator);

        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(Keys.DELETE);
        el.sendKeys(text);
    }

    // ---------- validation ----------
    public static boolean isDisplayed(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
