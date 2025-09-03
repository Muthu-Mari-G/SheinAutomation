package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_003{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement firstItem = driver.findElement(By.cssSelector("a[href*='/product/']:first-child"));
            firstItem.click();
            driver.findElement(By.cssSelector("button.add-wishlist")).click();
            System.out.println("TS005_TC_003 PASS: Item added to wishlist");
        } catch(Exception e) {
            System.out.println("TS005_TC_003 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS005_TC003_AddWishlist");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
