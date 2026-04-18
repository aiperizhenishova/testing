package aiperi.sleep_command;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class NavigationMethods {
    public static void main(String[] args) throws MalformedURLException{
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        URL someUrl = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.manage().window().maximize();

//        driver.findElement(By.xpath("//a[@target='_blank']")).click();
        driver.navigate().back();
//        Thread.sleep(10000);
        driver.navigate().forward();

    }
}
