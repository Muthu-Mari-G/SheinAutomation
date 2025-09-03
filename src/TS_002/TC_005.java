package TS_002;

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
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            WebElement forgotLink = driver.findElement(By.xpath("//a[contains(text(),'Forgot password')]"));
            if(forgotLink.isDisplayed()) {
                System.out.println("TC_005 PASS: Forgot password link visible");
            } else {
                System.out.println("TC_005 FAIL: Forgot password link missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC005_Forgot");
            }
        } catch(Exception e) {
            System.out.println("TC_005 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC005_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
