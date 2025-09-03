package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_008 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            driver.findElement(By.cssSelector("button.add-wishlist")).click();
            WebElement image = driver.findElement(By.cssSelector("img.wishlist-product-img"));
            if(image.isDisplayed()) {
                System.out.println("TS005_TC_008 PASS: Wishlist product image visible");
            } else {
                System.out.println("TS005_TC_008 FAIL: Wishlist product image missing");
                ScreenshotUtil.takeScreenshot(driver, "TS005_TC008_Image");
            }
        } catch(Exception e) {
            System.out.println("TS005_TC_008 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC008_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
