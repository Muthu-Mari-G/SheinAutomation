package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_009{
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement title = driver.findElement(By.cssSelector("p.product-title"));
            if(title.isDisplayed()) {
                System.out.println("TS004_TC_009 PASS: Product title displayed");
            } else {
                System.out.println("TS004_TC_009 FAIL: Product title missing");
                ScreenshotUtil.takeScreenshot(driver, "TS004_TC009_Title");
            }
        } catch(Exception e) {
            System.out.println("TS004_TC_009 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS004_TC009_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
