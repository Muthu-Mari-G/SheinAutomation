package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_009 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement lang = driver.findElement(By.cssSelector("div[data-testid='language']"));
            if(lang.isDisplayed()) {
                System.out.println("TC_009 PASS: Language selector visible");
            } else {
                System.out.println("TC_009 FAIL: Language selector missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_009_Language");
            }
        } catch(Exception e) {
            System.out.println("TC_009 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_009_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
