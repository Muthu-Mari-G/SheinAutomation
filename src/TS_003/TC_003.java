package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import TS_001.ScreenshotUtil;

public class TC_003 {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.sheinindia.in/");
            driver.findElement(By.cssSelector("input[type='search']")).sendKeys("dress");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            WebElement firstItem = driver.findElement(By.cssSelector("a[href*='/product/']:first-child"));
            firstItem.click();
            WebElement addToCart = driver.findElement(By.cssSelector("button.add-to-cart"));
            addToCart.click();
            System.out.println("TS003_TC_003 PASS: Item added to cart");
        } catch(Exception e) {
            System.out.println("TS003_TC_003 FAIL: " + e.getMessage());
            ScreenshotUtil.takeScreenshot(driver, "TS003_TC003_AddItem");
        } finally {
            if(driver != null) driver.quit();
        }
    }
}
