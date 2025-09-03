package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_004{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            WebElement loginBtn = driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
            if(loginBtn.isDisplayed()) {
                System.out.println("TC_004 PASS: Login button visible");
            } else {
                System.out.println("TC_004 FAIL: Login button missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC004_Login");
            }
        } catch(Exception e) {
            System.out.println("TC_004 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC004_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
