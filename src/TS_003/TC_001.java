package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_001 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement cart = driver.findElement(By.cssSelector("a[href*='cart']"));
            if(cart.isDisplayed()) {
                System.out.println("TS003_TC_001 PASS: Cart icon visible");
            } else {
                System.out.println("TS003_TC_001 FAIL: Cart icon missing");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC001_CartIcon");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_001 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC001_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
