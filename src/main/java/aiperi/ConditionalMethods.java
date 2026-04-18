package aiperi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        WebElement userInput = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        userInput.sendKeys("Admin");

        WebElement passInput = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        passInput.sendKeys("admin123");

        WebElement btn = driver.findElement(By.xpath("//button[type='submit']"));
        btn.click();
        Thread.sleep(5000);

        WebElement span = driver.findElement(By.xpath("//span[text()='PIN']"));
        span.click();
        Thread.sleep(5000);


        WebElement selectDiv = driver.findElement(By.xpath("//div[text()='-- Select --']"));
        selectDiv.click();
        Thread.sleep(2000);
        System.out.println(selectDiv.isSelected());




//        driver.findElement(By.linkText("Register")).click();
//
////        WebElement link = driver.findElement(By.linkText("Register"));
////        link.click();
////        WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
////        System.out.println(logo.isDisplayed());
////
//        WebElement gender = driver.findElement(By.xpath("//input[@value='M']"));
//        gender.click();
//        System.out.println(gender.isSelected());



    }
}
