package test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Autocomplete {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\eyasa\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        WebElement autocomplete= driver.findElement(By.id("autocomplete"));
        autocomplete.sendKeys("1555 Park blvd , Palo Alto, CA");

        driver.get("https://formy-project.herokuapp.com/autocomplete");

        driver.quit();
    }
}
