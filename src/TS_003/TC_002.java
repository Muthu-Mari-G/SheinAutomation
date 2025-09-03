package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_002 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='cart']")).click();
            WebElement emptyMsg = driver.findElement(By.xpath("//div[contains(text(),'Your cart is empty')]"));
            if(emptyMsg.isDisplayed()) {
                System.out.println("TS003_TC_002 PASS: Empty cart message displayed");
            } else {
                System.out.println("TS003_TC_002 FAIL: Empty cart message missing");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC002_EmptyCart");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_002 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC002_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
