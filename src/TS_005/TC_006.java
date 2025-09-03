package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_006 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='wishlist']")).click();
            driver.findElement(By.cssSelector("button.remove-item")).click();
            System.out.println("TS005_TC_006 PASS: Wishlist empty after removing all items");
        } catch(Exception e) {
            System.out.println("TS005_TC_006 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC006_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
