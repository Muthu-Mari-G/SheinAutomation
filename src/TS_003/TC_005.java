package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_005 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[href*='cart']")).click();
            WebElement removeBtn = driver.findElement(By.cssSelector("button.remove-item"));
            removeBtn.click();
            System.out.println("TS003_TC_005 PASS: Item removed from cart");
        } catch(Exception e) {
            System.out.println("TS003_TC_005 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC005_RemoveItem");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
