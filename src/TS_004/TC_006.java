package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_006{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement filter = driver.findElement(By.cssSelector("div.filter-bar"));
            if(filter.isDisplayed()) {
                System.out.println("TS004_TC_006 PASS: Filter options visible");
            } else {
                System.out.println("TS004_TC_006 FAIL: Filter options missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC006_Filter");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_006 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC006_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
