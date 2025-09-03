package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_003 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement search = driver.findElement(By.cssSelector("input[type='search']"));
            if(search.isDisplayed()) {
                System.out.println("TC_003 PASS: Search bar visible");
            } else {
                System.out.println("TC_003 FAIL: Search bar missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_003_SearchBar");
            }
        } catch(Exception e) {
            System.out.println("TC_003 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_003_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
