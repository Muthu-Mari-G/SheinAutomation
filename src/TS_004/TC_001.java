package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_001 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement searchBox = driver.findElement(By.cssSelector("input[type='search']"));
            if(searchBox.isDisplayed()) {
                System.out.println("TS004_TC_001 PASS: Search box visible");
            } else {
                System.out.println("TS004_TC_001 FAIL: Search box missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC001_SearchBox");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_001 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC001_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
