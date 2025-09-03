package TS_002;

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
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            WebElement logoutLink = driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]"));
            if(logoutLink.isDisplayed()) {
                System.out.println("TC_010 PASS: Logout link visible");
            } else {
                System.out.println("TC_010 FAIL: Logout link missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC010_Logout");
            }
        } catch(Exception e) {
            System.out.println("TC_010 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC010_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
