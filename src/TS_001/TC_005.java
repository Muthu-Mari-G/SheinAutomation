package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_005 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement profile = driver.findElement(By.cssSelector("a[data-testid='header-account']"));
            if(profile.isDisplayed()) {
                System.out.println("TC_005 PASS: Profile icon visible");
            } else {
                System.out.println("TC_005 FAIL: Profile icon missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_005_Profile");
            }
        } catch(Exception e) {
            System.out.println("TC_005 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_005_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
