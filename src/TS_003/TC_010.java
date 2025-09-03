package TS_003;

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
            WebElement count = driver.findElement(By.cssSelector("span.cart-count"));
            if(count.getText().equals("0")) {
                System.out.println("TS003_TC_010 PASS: Cart icon shows 0 items");
            } else {
                System.out.println("TS003_TC_010 FAIL: Cart count not zero");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC010_CartCountZero");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_010 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC010_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
