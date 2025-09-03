package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import TS_001.ScreenshotUtil;

public class TC_010 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            driver.findElement(By.cssSelector("button.add-wishlist")).click();
            driver.findElement(By.cssSelector("a[href*='wishlist']")).click();
            if(driver.getCurrentUrl().contains("/wishlist")) {
                System.out.println("TS005_TC_010 PASS: Wishlist page navigated successfully");
            } else {
                System.out.println("TS005_TC_010 FAIL: Did not navigate to wishlist page");
                ScreenshotUtil.takeScreenshot(driver, "TS005_TC010_Navigate");
            }
        } catch(Exception e) {
            System.out.println("TS005_TC_010 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC010_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
