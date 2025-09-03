package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_006 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            WebElement googleBtn = driver.findElement(By.cssSelector("button[data-testid='login-google']"));
            WebElement facebookBtn = driver.findElement(By.cssSelector("button[data-testid='login-facebook']"));
            if(googleBtn.isDisplayed() && facebookBtn.isDisplayed()) {
                System.out.println("TC_006 PASS: Social login buttons visible");
            } else {
                System.out.println("TC_006 FAIL: Social login buttons missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC006_Social");
            }
        } catch(Exception e) {
            System.out.println("TC_006 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC006_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
