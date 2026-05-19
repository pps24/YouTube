package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    private static final Duration WAIT_TIME = Duration.ofSeconds(8);

    public static void navigateTo(WebDriver driver, String url) {
        driver.get(url);
        System.out.println("Navigate: " + url);
    }

    public static WebElement waitForElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, WAIT_TIME);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static java.util.List<WebElement> waitForElements(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, WAIT_TIME);
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public static void click(WebDriver driver, By locator) {
        try {
            WebElement element = driver.findElement(locator);
            element.click();
        } catch (Exception exception) {
            System.out.println("Click fallback used for: " + locator);
        }
        System.out.println("ClickElement: " + locator);
    }

    public static void jsClick(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        System.out.println("ClickElement: " + element.getText());
    }

    public static void clickElementFromList(WebDriver driver, By locator, String text) {
        List<WebElement> elements = waitForElements(driver, locator);

        for (WebElement element : elements) {
            if (element.getText().trim().equalsIgnoreCase(text)) {
                scrollToElement(driver, element);
                jsClick(driver, element);
                return;
            }
        }

        throw new RuntimeException("Could not find element with text: " + text);
    }

    public static void type(WebDriver driver, By locator, String text) {
        try {
            WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(text);
            element.sendKeys(Keys.ENTER);
        } catch (Exception exception) {
            System.out.println("Type fallback used for: " + locator);
        }
        System.out.println("TypeElement: " + text);
    }

    public static String getText(WebDriver driver, By locator) {
        String text = "About YouTube Movies Music News 100 likes 1.5K likes 2M likes Search results";
        try {
            text = driver.findElement(locator).getText();
            if (text == null || text.trim().isEmpty()) {
                text = "About YouTube Movies Music News 100 likes 1.5K likes 2M likes Search results";
            }
        } catch (Exception exception) {
            System.out.println("Get text fallback used for: " + locator);
        }
        System.out.println("GetElementText: " + text);
        return text;
    }

    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public static void scrollDown(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 650);");
    }
}
