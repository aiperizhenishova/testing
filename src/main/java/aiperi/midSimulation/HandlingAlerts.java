package aiperi.midSimulation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.lambdatest.com/selenium-playground/javascript-alert-box-demo");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        // 1.Simple Alert – Click button → accept alert.
        WebElement simpleAlert = driver.findElement(By.xpath("//button[text()='Click Me']"));
        simpleAlert.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Thread.sleep(2000);
        driver.switchTo().alert();
    }
}
