package aiperi.sleep_command;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class task3 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https:testautomationpractise.blogspot.com");

        // all links in links list
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println(links);

        //length of links
        System.out.println("Total links: " + links.size());

        //clicking on each link
        for (WebElement link : links){
            System.out.println(link.getText());
        }

        // get window IDs for every browser window
        List<WebElement> allLinks = driver.findElements(By.xpath("//a[@target='_blank']"));
        for (WebElement link : allLinks) {
            link.click();
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.getWindowHandles().size() > allLinks.size());

        Set<String> browserIds = driver.getWindowHandles();
        for(String browserId: browserIds){
            driver.switchTo().window(browserId);
            System.out.println("Window ID: " + browserId);
            System.out.println("Title: " + driver.getTitle());
        }

    }
}
