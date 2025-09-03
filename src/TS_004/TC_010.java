package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
            WebElement firstProduct = driver.findElement(By.cssSelector("a[href*='/product/']"));
            firstProduct.click();
            if(driver.getCurrentUrl().contains("/product/")) {
                System.out.println("TS004_TC_010 PASS: Clicked product navigates to product page");
            } else {
                System.out.println("TS004_TC_010 FAIL: Did not navigate to product page");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC010_Navigate");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_010 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC010_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
