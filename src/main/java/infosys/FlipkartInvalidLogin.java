package infosys;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlipkartInvalidLogin {

	public static void main(String[] args) {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.flipkart.com/");
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement loginButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Login']")));
	loginButton.click();
	
	WebElement emailAddressTxtField=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.r4vIwl")));
	emailAddressTxtField.sendKeys("test@test.com");
	
	WebElement requestOtpButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Request OTP')]")));
	requestOtpButton.click();
	
		
	
	}

}
