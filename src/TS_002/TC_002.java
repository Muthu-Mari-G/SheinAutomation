package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_002 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement profile = driver.findElement(By.cssSelector("a[data-testid='header-account']"));
            profile.click();
            WebElement modal = driver.findElement(By.xpath("//div[contains(@class,'login-register')]"));
            if(modal.isDisplayed()) {
                System.out.println("TC_002 PASS: Login/Register modal opened");
            } else {
                System.out.println("TC_002 FAIL: Modal not opened");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC002_Modal");
            }
        } catch(Exception e) {
            System.out.println("TC_002 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC002_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
