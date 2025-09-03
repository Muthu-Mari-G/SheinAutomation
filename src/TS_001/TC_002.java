package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_002 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement logo = driver.findElement(By.cssSelector("a[aria-label='SHEIN']"));
            if(logo.isDisplayed()) {
                System.out.println("TC_002 PASS: Logo visible");
            } else {
                System.out.println("TC_002 FAIL: Logo not visible");
                ScreenshotUtil.takeScreenshot(driver, "TC_002_Logo");
            }
        } catch(Exception e) {
            System.out.println("TC_002 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_002_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
