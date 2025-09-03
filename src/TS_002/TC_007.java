package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_007 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            driver.findElement(By.cssSelector("div.login-register svg.close")).click();
            System.out.println("TC_007 PASS: Modal closed successfully");
        } catch(Exception e) {
            System.out.println("TC_007 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC007_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
