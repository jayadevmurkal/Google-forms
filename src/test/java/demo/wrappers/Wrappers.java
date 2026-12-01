package demo.wrappers;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {
    ChromeDriver driver;
    WebDriverWait wait;

    // Constructor initializing driver and explicit WebDriverWait
    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigate to target URL
    public void navigateToUrl(String url) {
        System.out.println("Navigating to URL: " + url);
        driver.get(url);
    }

    // Wait for element clickability, scroll into view, focus, and enter text
    public void enterText(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            try {
                element.click();
            } catch (Exception clickEx) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
            element.sendKeys(text);
            System.out.println("Entered text '" + text + "' into element: " + locator);
        } catch (Exception e) {
            System.out.println("Exception while entering text into " + locator + ": " + e.getMessage());
        }
    }

    // Wait for element clickability, scroll into view, and click
    public void clickElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            element.click();
            System.out.println("Clicked element: " + locator);
        } catch (Exception e) {
            System.out.println("Exception while clicking element " + locator + ": " + e.getMessage());
        }
    }

    // Select an option from a Google Forms custom div[@role='listbox'] dropdown
    public void selectDropdownOption(By dropdownLocator, String optionText) {
        try {
            // Open the custom listbox dropdown
            clickElement(dropdownLocator);
            // Locate and click the target option inside the floating listbox overlay
            By optionLocator = By.xpath("//div[@role='option']//span[normalize-space(text())='" + optionText + "']");
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            option.click();
            System.out.println("Selected dropdown option: " + optionText);
        } catch (Exception e) {
            System.out.println("Exception while selecting dropdown option '" + optionText + "': " + e.getMessage());
        }
    }

    // Wait for element visibility and return its trimmed text
    public String getElementText(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String text = element.getText().trim();
            System.out.println("Retrieved text '" + text + "' from element: " + locator);
            return text;
        } catch (Exception e) {
            System.out.println("Exception while getting text from " + locator + ": " + e.getMessage());
            return "";
        }
    }

    // Calculate current Unix epoch timestamp in seconds
    public long getCurrentEpochTime() {
        return Instant.now().getEpochSecond();
    }

    // Calculate date offset by given days and format according to pattern (e.g., dd-MM-yyyy)
    public String getFormattedDateMinusDays(int daysToSubtract, String pattern) {
        LocalDate targetDate = LocalDate.now().minusDays(daysToSubtract);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return targetDate.format(formatter);
    }

    // Wait until the browser URL contains the expected substring (e.g., "formResponse")
    public boolean waitForUrlContains(String substring, int timeoutSeconds) {
        try {
            WebDriverWait urlWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            return urlWait.until(ExpectedConditions.urlContains(substring));
        } catch (Exception e) {
            System.out.println("Timeout waiting for URL to contain '" + substring + "': " + e.getMessage());
            return false;
        }
    }
}