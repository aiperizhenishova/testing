package aiperi.handle_elements;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();

        //regular or simple alert with ok btn
//        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
//        Thread.sleep(4000);
//        driver.switchTo().alert().accept();  //click to OK btn to close a btn
//
//        Alert myAlert = driver.switchTo().alert();
//        System.out.println(myAlert.getText());
//        myAlert.accept();

        //confirmaion alert = ok & cancel btns
//        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
//        Thread.sleep(4000);
//        Alert myAlert = driver.switchTo().alert();
//        myAlert.accept();
//        System.out.println(myAlert);

        //prompt alert - input box + confirmation
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
        Thread.sleep(4000);

        Alert myAlert = driver.switchTo().alert();
        myAlert.sendKeys("Welcome");

        Thread.sleep(4000);
        myAlert.accept();
        System.out.println(myAlert);

    }
}
