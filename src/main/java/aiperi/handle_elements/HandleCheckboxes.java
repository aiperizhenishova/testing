package aiperi.handle_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandleCheckboxes {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com");
        driver.manage().window().maximize();

//        driver.findElement(By.xpath("//input[@id='sunday']")).click();


        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        System.out.println(checkboxes);
//
//        //1 way
//        for (int i = 0; i < checkboxes.size(); i++) {
//            checkboxes.get(i).click();
//        }
//
//        //2way
//        for (WebElement checkbox: checkboxes){
//            checkbox.click();
//        }



        //last 3 are checked
//        for (int i = 4; i < checkboxes.size(); i++) {
//            checkboxes.get(i).click();
//        }

        //first 3 are checked
        for (int i = 0; i < 3; i++) {
            checkboxes.get(i).click();
        }
//        for (WebElement checkbox: checkboxes){
//            checkboxes.click();
//        }
//        Thread.sleep(4000);

//
//        for (int i = 0; i < ; i++) {
//
//        }
    }
}
