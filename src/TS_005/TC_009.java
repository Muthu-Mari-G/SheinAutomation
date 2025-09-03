package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_009 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='wishlist']")).click();
            WebElement title = driver.findElement(By.cssSelector("p.wishlist-product-title"));
            if(title.isDisplayed()) {
                System.out.println("TS005_TC_009 PASS: Wishlist product title visible");
            } else {
                System.out.println("TS005_TC_009 FAIL: Wishlist product title missing");
                ScreenshotUtil.takeScreenshot(driver, "TS005_TC009_Title");
            }
        } catch(Exception e) {
            System.out.println("TS005_TC_009 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC009_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
