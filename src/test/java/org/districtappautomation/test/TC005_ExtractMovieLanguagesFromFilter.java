package org.districtappautomation.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class TC005_ExtractMovieLanguagesFromFilter {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.district.in/movies/");
    }

    @Test
    public void clickFilterClickLanguageAndDisplayLanguages() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<String> movieLanguages = new ArrayList<>();

        // 1️⃣ Click Filters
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

        // ✅ 3️⃣ WAIT until Language panel becomes ACTIVE
        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//div[contains(@class,'filter-active')]")
                )
        );

        // 4️⃣ Now fetch only language values

        List<WebElement> languages = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//div[contains(@class,'dds-bg-surface-secondary')]"
                                + "//div[contains(@class,'checkbox-container')]"
                        )
                )
        );


        System.out.println("Languages available for Movies:");
        for (WebElement lang : languages) {
            String languageName = lang.getText().trim();
            movieLanguages.add(languageName);
            System.out.println(languageName);
        }

        // Assertion
        Assert.assertTrue(movieLanguages.size() > 0, "No languages extracted!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}