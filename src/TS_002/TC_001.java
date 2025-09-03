package TS_002;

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
            WebElement profile = driver.findElement(By.cssSelector("a[data-testid='header-account']"));
            if(profile.isDisplayed()) {
                System.out.println("TC_001 PASS: Profile icon visible");
            } else {
                System.out.println("TC_001 FAIL: Profile icon missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC001_ProfileIcon");
            }
        } catch(Exception e) {
            System.out.println("TC_001 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC001_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
