package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_010 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement womenCat = driver.findElement(By.xpath("//a[contains(text(),'WOMEN')]"));
            if(womenCat.isDisplayed()) {
                System.out.println("TC_010 PASS: WOMEN category visible");
            } else {
                System.out.println("TC_010 FAIL: WOMEN category missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_010_Women");
            }
        } catch(Exception e) {
            System.out.println("TC_010 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_010_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
