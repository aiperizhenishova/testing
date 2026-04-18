package aiperi.sleep_command;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWait {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();


        WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(7));   //declare

        WebElement userNameInput = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
        userNameInput.sendKeys("Admin");

        WebElement userPasswordInput = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
        userPasswordInput.sendKeys("admin123");

        WebElement btnInput = myWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        btnInput.click();


    }
}
