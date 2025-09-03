package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_007 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("a[data-testid='header-account']")).click();
            WebElement registerBtn = driver.findElement(By.xpath("//a[contains(text(),'Register')]"));
            if(registerBtn.isDisplayed()) {
                System.out.println("TC_007 PASS: Register button visible");
            } else {
                System.out.println("TC_007 FAIL: Register button missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_007_Register");
            }
        } catch(Exception e) {
            System.out.println("TC_007 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_007_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
