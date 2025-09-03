package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_002 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement searchBtn = driver.findElement(By.cssSelector("button[type='submit']"));
            if(searchBtn.isDisplayed()) {
                System.out.println("TS004_TC_002 PASS: Search button visible");
            } else {
                System.out.println("TS004_TC_002 FAIL: Search button missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC002_SearchButton");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_002 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC002_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
