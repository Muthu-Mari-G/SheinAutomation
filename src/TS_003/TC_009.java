package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_009{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement cart = driver.findElement(By.cssSelector("a[href*='cart']"));
            cart.click();
            WebElement tooltip = driver.findElement(By.cssSelector("div.cart-tooltip"));
            if(tooltip.isDisplayed()) {
                System.out.println("TS003_TC_009 PASS: Cart tooltip visible");
            } else {
                System.out.println("TS003_TC_009 FAIL: Cart tooltip missing");
                ScreenshotUtil.takeScreenshot(driver, "TS003_TC009_Tooltip");
            }
        } catch(Exception e) {
            System.out.println("TS003_TC_009 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC009_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
