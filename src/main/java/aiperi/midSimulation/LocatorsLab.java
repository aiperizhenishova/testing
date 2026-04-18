package aiperi.midSimulation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LocatorsLab {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.lambdatest.com/selenium-playground/simple-form-demo");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        Thread.sleep(2000);
        WebElement userInput = driver.findElement(By.xpath("//input[@id='user-message']"));
        userInput.sendKeys("Hello");

        Thread.sleep(2000);
        WebElement btn = driver.findElement(By.xpath("//button[@id='showInput']"));
        btn.click();

        driver.get(" https://www.lambdatest.com/selenium-playground/input-form-demo");

        Thread.sleep(2000);
        WebElement nameInput = driver.findElement(By.name("name"));
        nameInput.sendKeys("Aiperi");

        Thread.sleep(2000);
        WebElement emailInput = driver.findElement(By.cssSelector("#inputEmail4"));
        emailInput.sendKeys("aiperiblin@gmail.com");

        Thread.sleep(2000);
        WebElement  zipInput = driver.findElement(By.xpath("//input[@id='inputZip']"));
        zipInput.sendKeys("720048");

        WebElement link = driver.findElement(By.linkText("MCP Server"));
        System.out.println(link.getText());

        WebElement partialLink = driver.findElement(By.partialLinkText("Performance"));
        System.out.println(partialLink.getText());
    }
}
