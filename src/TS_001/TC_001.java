package TS_001;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_001 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            String title = driver.getTitle();
            if(title.contains("SHEIN")) {
                System.out.println("TC_001 PASS: Home title verified");
            } else {
                System.out.println("TC_001 FAIL: Title mismatch");
                ScreenshotUtil.takeScreenshot(driver, "TC_001_HomeTitle");
            }
        } catch(Exception e) {
            System.out.println("TC_001 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TC_001_Exception");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
