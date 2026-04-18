package aiperi.handle_elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthenticatedPopUp {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
       driver.get("https://the-internet.herokuapp.com/basic_auth");
//        driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
    }
}
