package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_007{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement wishlistIcon = driver.findElement(By.cssSelector("a[href*='wishlist']"));
            wishlistIcon.click();
            WebElement tooltip = driver.findElement(By.cssSelector("div.wishlist-tooltip"));
            if(tooltip.isDisplayed()) {
                System.out.println("TS005_TC_007 PASS: Wishlist tooltip visible");
            } else {
                System.out.println("TS005_TC_007 FAIL: Wishlist tooltip missing");
                ScreenshotUtil.takeScreenshot(driver, "TS005_TC007_Tooltip");
            }
        } catch(Exception e) {
            System.out.println("TS005_TC_007 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC007_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
