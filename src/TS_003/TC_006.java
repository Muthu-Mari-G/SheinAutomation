package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_006 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='cart']")).click();
            WebElement subtotal = driver.findElement(By.cssSelector("span.cart-subtotal"));
            if(subtotal.isDisplayed()) {
                System.out.println("TS003_TC_006 PASS: Cart subtotal visible");
            } else {
                System.out.println("TS003_TC_006 FAIL: Cart subtotal missing");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC006_Subtotal");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_006 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC006_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
