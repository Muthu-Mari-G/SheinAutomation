package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_003 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement searchBox = driver.findElement(By.cssSelector("input[type='search']"));
            searchBox.sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement firstResult = driver.findElement(By.cssSelector("a[href*='/product/']"));
            if(firstResult.isDisplayed()) {
                System.out.println("TS004_TC_003 PASS: Valid search results displayed");
            } else {
                System.out.println("TS004_TC_003 FAIL: No results displayed");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC003_SearchResult");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_003 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC003_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
