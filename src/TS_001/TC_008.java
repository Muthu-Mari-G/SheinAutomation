package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_008 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            WebElement footer = driver.findElement(By.tagName("footer"));
            if(footer.isDisplayed()) {
                System.out.println("TC_008 PASS: Footer visible");
            } else {
                System.out.println("TC_008 FAIL: Footer missing");
                ScreenshotUtil.takeScreenshot(driver, "TC_008_Footer");
            }
        } catch(Exception e) {
            System.out.println("TC_008 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_008_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
