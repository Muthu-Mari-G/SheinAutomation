package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_005 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement searchBox = driver.findElement(By.cssSelector("input[type='search']"));
            searchBox.sendKeys("dress");
            WebElement suggestion = driver.findElement(By.cssSelector("div.search-suggestion"));
            if(suggestion.isDisplayed()) {
                System.out.println("TS004_TC_005 PASS: Auto-suggestions displayed");
            } else {
                System.out.println("TS004_TC_005 FAIL: Auto-suggestions missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC005_Suggestions");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_005 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC005_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
