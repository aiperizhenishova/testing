package aiperi.sleep_command;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HandleBrowserWindows {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[@target='_blank']")).click();

        //1st approach
        Set<String> browserIds = driver.getWindowHandles();
        for(String browserId: browserIds){
            String title = driver.switchTo().window(browserId).getTitle();

            if (title.equals("orangeHRM")){
                System.out.println(driver.getCurrentUrl());
            }else {
                System.out.println(driver.getCurrentUrl());
            }
        }

//        List<String> browserIdsList = new ArrayList(browserIds);
//        String parentId = browserIdsList.get(0);
//        String childId = browserIdsList.get(1);
//
//        driver.switchTo().window(childId);  //swithching to another title
//        System.out.println(parentId);
//        System.out.println(childId);
//        System.out.println(driver.getTitle());

    }
}
