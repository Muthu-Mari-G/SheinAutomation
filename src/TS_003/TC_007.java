package TS_003;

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
            driver.findElement(By.cssSelector("a[href*='cart']")).click();
            WebElement checkout = driver.findElement(By.cssSelector("button.proceed-checkout"));
            if(checkout.isDisplayed()) {
                System.out.println("TS003_TC_007 PASS: Proceed to checkout visible");
            } else {
                System.out.println("TS003_TC_007 FAIL: Proceed button missing");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC007_Checkout");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_007 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC007_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
