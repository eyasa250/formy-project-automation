import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToActiveWindow {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\eyasa\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();


        driver.get("https://formy-project.herokuapp.com/switch-window");
        Thread.sleep(2000); // ⏱️ wait 2 seconds

        WebElement newTabButton = driver.findElement(By.id("new-tab-button"));
        newTabButton.click();
        Thread.sleep(2000); // ⏱️ wait 2 seconds — see the new tab open

        String originalHandle = driver.getWindowHandle();
        Thread.sleep(1000); // ⏱️ wait 1 second

        for (String handle1: driver.getWindowHandles()){
            driver.switchTo().window(handle1);
            Thread.sleep(2000); // ⏱️ wait 2 seconds on each window

        }
        driver.switchTo().window(originalHandle);
        Thread.sleep(2000); // ⏱️ wait 2 seconds before closing

        driver.quit();
    }
}
