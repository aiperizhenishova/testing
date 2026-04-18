package aiperi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WebDriverMethods {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(500);
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());


        driver.findElement(By.linkText("OrangeHRM, Inc")).click();

        System.out.println(driver.getPageSource());
        String windowId = driver.getWindowHandle();
        Set<String>windowsIDs = driver.getWindowHandles();

        System.out.println(windowId);
        System.out.println(windowsIDs);
    }
}

