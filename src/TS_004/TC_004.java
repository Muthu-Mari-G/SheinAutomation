package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_004 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement searchBox = driver.findElement(By.cssSelector("input[type='search']"));
            searchBox.sendKeys("xyzabc123");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement noResult = driver.findElement(By.xpath("//div[contains(text(),'No results')]"));
            if(noResult.isDisplayed()) {
                System.out.println("TS004_TC_004 PASS: No results displayed for invalid search");
            } else {
                System.out.println("TS004_TC_004 FAIL: Unexpected search results found");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC004_InvalidSearch");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_004 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC004_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
