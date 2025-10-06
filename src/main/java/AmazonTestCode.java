import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AmazonTestCode {
    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1. Open Amazon
        driver.get("https://www.amazon.in");

        // 2. Search for mobiles
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
        driver.findElement(By.id("nav-search-submit-button")).click();

        // 3. Scroll twice
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < 2; i++) {
            js.executeScript("window.scrollBy(0,1000)");
            Thread.sleep(2000);
        }

        // 4. Get the 7th listed mobile (generic XPath)
        List<WebElement> mobiles = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));

        if (mobiles.size() >= 7) {
            WebElement seventhMobile = mobiles.get(6); // index starts at 0
            System.out.println("7th Mobile Text: " + seventhMobile.getText());

            // Generic XPath for 7th mobile
            String genericXPath = "(//div[@data-component-type='s-search-result'])[7]";
            System.out.println("Generic XPath: " + genericXPath);
        } else {
            System.out.println("Less than 7 results found.");
        }

        driver.quit();
    }
}
