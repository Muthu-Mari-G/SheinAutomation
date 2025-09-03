package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_008 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement profile = driver.findElement(By.cssSelector("a[data-testid='header-account']"));
            profile.click();
            WebElement dropdown = driver.findElement(By.cssSelector("div.login-register"));
            if(dropdown.isDisplayed()) {
                System.out.println("TC_008 PASS: Profile dropdown visible");
            } else {
                System.out.println("TC_008 FAIL: Profile dropdown missing");
                ScreenshotUtil.takeScreenshot(driver, "TS002_TC008_Dropdown");
            }
        } catch(Exception e) {
            System.out.println("TC_008 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS002_TC008_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
