package runner;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;
import org.testng.annotations.Test;
import utils.EventHandler;

public class TestSample {

    public static WebDriver driver;

    @Test
    public void testMain() {
        try {
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), new ChromeOptions());
            
            // Maximize the browser window
            driver.manage().window().maximize();
                       
            // Add the implicit wait
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
                     
            // Add the page load timeout
            driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(10));
                      
            // Initialize the event listener
            WebDriverListener listener = new EventHandler();
            driver = new EventFiringDecorator<>(listener).decorate(driver);

            // Start your script from here
            driver.get("https://demo.automationtesting.in/Alerts.html");

            // Perform any additional actions (e.g., interacting with elements)
             // Step 2: Handle Alert with OK
            WebElement alertWithOkBtn = driver.findElement(By.xpath("//button[contains(text(),'click the button to display an alert box:')]"));
            alertWithOkBtn.click();
            Alert alert = driver.switchTo().alert();
            alert.accept(); // Accept the first alert

            // Step 3: Click "Alert with OK & Cancel" tab
            WebElement alertWithOkCancelTab = driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]"));
            alertWithOkCancelTab.click();

            // Step 4: Handle Confirm box: Click button to display confirm box
            WebElement confirmBoxBtn = driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box')]"));
            confirmBoxBtn.click();
            Alert confirmAlert = driver.switchTo().alert();
            confirmAlert.dismiss(); // Dismiss the confirm alert (Cancel)
        
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
