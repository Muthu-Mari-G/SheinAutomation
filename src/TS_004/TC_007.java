package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_007 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement sort = driver.findElement(By.cssSelector("div.sort-bar"));
            if(sort.isDisplayed()) {
                System.out.println("TS004_TC_007 PASS: Sort options visible");
            } else {
                System.out.println("TS004_TC_007 FAIL: Sort options missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC007_Sort");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_007 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC007_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
