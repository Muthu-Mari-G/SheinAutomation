package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_004{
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
            driver.findElement(By.cssSelector("button.add-to-cart")).click();
            WebElement cartCount = driver.findElement(By.cssSelector("span.cart-count"));
            if(Integer.parseInt(cartCount.getText()) > 0) {
                System.out.println("TS003_TC_004 PASS: Cart count updated");
            } else {
                System.out.println("TS003_TC_004 FAIL: Cart count not updated");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC004_CartCount");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_004 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC004_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
