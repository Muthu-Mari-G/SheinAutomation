package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_004 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement cart = driver.findElement(By.cssSelector("a[href*='cart']"));
            if(cart.isDisplayed()) {
                System.out.println("TC_004 PASS: Cart icon visible");
            } else {
                System.out.println("TC_004 FAIL: Cart icon missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_004_CartIcon");
            }
        } catch(Exception e) {
            System.out.println("TC_004 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_004_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
