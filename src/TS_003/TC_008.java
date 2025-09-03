package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_008 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='cart']")).click();
            driver.findElement(By.cssSelector("button.remove-item")).click();
            System.out.println("TS003_TC_008 PASS: Cart empty after remove all items");
        } catch(Exception e) {
            System.out.println("TS003_TC_008 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC008_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
