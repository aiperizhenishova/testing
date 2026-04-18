package aiperi.midSimulation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingCheckboxes {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.lambdatest.com/selenium-playground/checkbox-demo");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1.Single checkbox – Select and verify if selected.
//        WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
//        checkbox.click();
//
//        if (checkbox.isSelected()){
//            System.out.println("It is selected");
//        }else {
//            System.out.println("It is not selected");
//        }


        // 2.Multiple checkboxes – Select all options.
        List<WebElement> allCheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for (WebElement currentCheckbox : allCheckboxes){
            currentCheckbox.click();
        }


        // 3.Unselect specific checkboxes.
        for (int i = 0; i < 3; i++) {
            driver.findElements(By.xpath("//input[@type='checkbox']")).get(i).click();
        }


        // 4.Check if a checkbox is already selected before clicking.
//        Thread.sleep(2000);
        for (int i = 0; i < allCheckboxes.size(); i++) {
            WebElement checkbox = driver.findElements(By.xpath("//input[@type='checkbox']")).get(i);
            if (!checkbox.isSelected()){
                checkbox.click();
            }else {
                System.out.println("Checkbox is already clicked " + i);
            }
        }


        // 5.Count number of checkboxes on the page.
        System.out.println("Number of all checkboxes are: " + driver.findElements(By.xpath("//input[@type='checkbox']")).size());

    }
}
