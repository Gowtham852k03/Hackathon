package org.districtappautomation.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class TC004_SingleSelectLanguageFilter {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.district.in/movies/");
    }

    @Test
    public void singleSelectLanguageFromFilter() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1️⃣ Click Filter
        WebElement filterBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//span[normalize-space()='Filters']]")
                )
        );
        filterBtn.click();

        // 2️⃣ Click Language tab
        WebElement languageTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='Language']")
                )
        );
        languageTab.click();

        // 3️⃣ Select ONE language (English)
        WebElement englishLanguage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//div[contains(@class,'dds-bg-surface-secondary')]"
                                        + "//div[contains(@class,'checkbox-container')]"
                                        + "//span[normalize-space()='English']"
                        )
                )
        );

        englishLanguage.click();

        // 4️⃣ Verify English checkbox is selected
        WebElement englishCheckbox = englishLanguage.findElement(
                By.xpath("./preceding-sibling::span/preceding-sibling::input")
        );

        Assert.assertTrue(
                englishCheckbox.isSelected(),
                "English language checkbox is NOT selected"
        );

        System.out.println("✅ Single checkbox is selected successfully");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}