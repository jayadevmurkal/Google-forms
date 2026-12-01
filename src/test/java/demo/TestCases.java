package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test Case: testCase01 - Google Form Automation");
        Wrappers wrappers = new Wrappers(driver);

        // 1. Navigate to the Google Form
        String formUrl = "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";
        wrappers.navigateToUrl(formUrl);

        // 2. Fill in "Crio Learner" in the 1st text box
        By nameInput = By.xpath("(//input[@type='text'])[1]");
        wrappers.enterText(nameInput, "Crio Learner");

        // 3. Enter motivation message appended with current epoch time in textarea
        long epochTime = wrappers.getCurrentEpochTime();
        String motivationMessage = "I want to be the best QA Engineer! " + epochTime;
        By motivationTextArea = By.xpath("//textarea");
        wrappers.enterText(motivationTextArea, motivationMessage);

        // 4. Select Automation Testing experience radio button (adjust label to match form option)
        By experienceRadio = By.xpath("//div[@role='radio' and @aria-label='6 - 10']");
        wrappers.clickElement(experienceRadio);

        // 5. Select Java, Selenium, and TestNG checkboxes
        String[] skills = {"Java", "Selenium", "TestNG"};
        for (String skill : skills) {
            By skillCheckbox = By.xpath("//div[@role='checkbox' and @aria-label='" + skill + "']");
            wrappers.clickElement(skillCheckbox);
        }

        // 6. Select how you would like to be addressed from the custom dropdown
        By addressDropdown = By.xpath("//div[@role='listbox']");
        wrappers.selectDropdownOption(addressDropdown, "Mr");

        // 7. Calculate current date minus 7 days dynamically and enter in date field
        String sevenDaysAgo = wrappers.getFormattedDateMinusDays(7, "dd-MM-yyyy");
        By dateInput = By.xpath("//input[@type='date']");
        wrappers.enterText(dateInput, sevenDaysAgo);

        // 8. Enter time 07:30 into Hour and Minute fields
        By hourInput = By.xpath("//input[@aria-label='Hour']");
        By minuteInput = By.xpath("//input[@aria-label='Minute']");
        wrappers.enterText(hourInput, "07");
        wrappers.enterText(minuteInput, "30");

        // 9. Submit the form
        By submitButton = By.xpath("//div[@role='button']//span[normalize-space(text())='Submit']");
        wrappers.clickElement(submitButton);

        // Wait for redirect to formResponse confirmation page
        wrappers.waitForUrlContains("formResponse", 20);

        // 10. Capture and print the confirmation message ("Thanks for your response, Automation Wizard!")
        By confirmationMessageLocator = By.xpath("//div[contains(@class,'vHW8K')]");
        String confirmationMessage = wrappers.getElementText(confirmationMessageLocator);
        System.out.println("Form Submission Confirmation: " + confirmationMessage);
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();
    }
}