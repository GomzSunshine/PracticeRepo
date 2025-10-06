package rahulShettyDemo;

import java.io.File;
import java.nio.file.*;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.io.Files;

public class PracticeAutomation {

	static ExtentReports extent;
	static ExtentTest test;

	private static void scrollToElement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public static void main(String[] args) {

		// Setup Extent Report
		String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
		reporter.config().setReportName("Selenium WebElements Test Report");
		reporter.config().setDocumentTitle("Automation Report");

		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Gomathi Priya");
		test = extent.createTest("WebElementsDemo Test");

		// setup chrome driver
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		try {
			// Navigate to sample url
			driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			test.pass("Navigated to the Practice website URL");

			// 1. Check if title of the page matches with expected one
			System.out.println(" \n 1. Check if title of the page matches with expected one \n");
			String ExpectedPageTitle = "Practice Page";
			String ActualPageTitle = driver.getTitle();
			System.out.println("Title of the page is " + ActualPageTitle);
			if (ActualPageTitle.equalsIgnoreCase(ExpectedPageTitle)) {
				Assert.assertEquals(ExpectedPageTitle, ActualPageTitle);
				test.pass("Page title equals 'Practice Page'");
			} else {
				test.fail("Title mismatch");
			}

			// 2. Check if button is present and click
			System.out.println("\n 2. Check if button is present and click \n");
			String ParentWindow = driver.getWindowHandle();
			WebElement btn = driver.findElement(By.id("openwindow"));
			scrollToElement(driver, btn);
			if (btn.isDisplayed()) {
				test.pass("Open Window button is present");
				btn.click();
			}

			// Switch back to main window
			System.out.println("Switch back to main window \n");
			driver.switchTo().window(ParentWindow);
			System.out.println("Switched back to parent window");

			// 3. Click a Radio button
			WebElement radio = driver.findElement(By.xpath("//input[@value='radio2']"));
			radio.click();
			test.pass("\n 3. Clicked on Radio button \n");

			// 4. Select a checkbox
			WebElement checkBox = driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
			checkBox.click();
			test.pass("\n 4. Clicked on checkbox \n");

			// 5. Select a value from the dropdown
			System.out.println("\n 5. Select a value from the dropdown \n");
			Select dropdown = new Select(driver.findElement(By.id("dropdown-class-example")));
			// dropdown.selectByContainsVisibleText("Option2");
			List<WebElement> options = dropdown.getOptions();
			System.out.println("Values in the dropdown are ");
			for (WebElement Options : options) {
				System.out.println(Options.getText());
				if (Options.getText().equalsIgnoreCase("Option2")) {
					Options.click();
					test.pass("Option 2 selected from the dropdown");
					break;
				}
			}

			// 6. suggestion class
			System.out.println("\n 6. Select a value from the suggestion box \n");
			WebElement suggestions = driver.findElement(By.xpath("//input[@type='text' and @id='autocomplete']"));
			suggestions.sendKeys("ind");
			List<WebElement> values = driver.findElements(By.cssSelector("li.ui-menu-item div"));
			System.out.println("Values in the suggestion box are ");
			for (WebElement suggestionValues : values) {
				System.out.println(suggestionValues.getText());
				if (suggestionValues.getText().equalsIgnoreCase("india")) {
					suggestionValues.click();
					test.pass("India is selected from the suggestion box");
					break;

				}

			}
			// 7. switch window
			System.out.println("\n 7. Handle child window \n");
			driver.findElement(By.id("openwindow")).click();
			Set<String> windows = driver.getWindowHandles();
			for (String win : windows) {
				driver.switchTo().window(win);
				if (driver.getTitle().contains("QAClick Academy")) {
					test.pass("Switched to child window successfully");
					driver.close();
					break;
				}
			}
			driver.switchTo().window(ParentWindow);
			test.pass("Switched back to parent window");

			// 8. handle alerts
			System.out.println("\n 8. Handle alerts \n");
			WebElement alertBtn = driver.findElement(By.id("alertbtn"));
			WebElement confirmBtn = driver.findElement(By.xpath("//input[@id='confirmbtn']"));
			WebElement textBox = driver.findElement(By.xpath("//input[@id='name']"));

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("alertbtn")));

			JavascriptExecutor je = (JavascriptExecutor) driver;
			je.executeScript("arguments[0].click();", alertBtn);

			Alert alert = driver.switchTo().alert();
			alert.accept();
			test.pass("Default alert accepted");

			textBox.sendKeys("Priya");
			alertBtn.sendKeys(Keys.ENTER);
			if (alert.getText().contains("Priya")) {
				test.pass("Customized alert displayed");
			} else {
				test.fail("Customized alert not displayed");
			}
			wait.until(ExpectedConditions.alertIsPresent());
			alert.accept();

			textBox.sendKeys("Priya");
			driver.findElement(By.xpath("//input[@id='confirmbtn']")).click();
			if (alert.getText().contains("Priya")) {
				test.pass("Customized alert displayed");
				wait.until(ExpectedConditions.alertIsPresent());
				alert.accept();
			} else {
				test.fail("Customized alert not displayed");
				alert.dismiss();
			}
			// dismiss alert
			textBox.sendKeys("Priya");
			confirmBtn.click();
			test.pass("dismiss alert");
			wait.until(ExpectedConditions.alertIsPresent());
			alert.dismiss();

			// 9. switch tab
			System.out.println("\n 9. Switching between tabs \n");
			WebElement openTabBtn = driver.findElement(By.id("opentab"));
			openTabBtn.click();
			Set<String> tabs = driver.getWindowHandles();
			for (String tab : tabs) {
				if (driver.getTitle().equalsIgnoreCase("QAClick Academy")) {
					driver.switchTo().window(tab);
					test.pass("Switched to chiold tab");
					driver.close();
					break;
				}
			}
			driver.switchTo().window(ParentWindow);
			test.pass("Switched back to parent tab");

			// 10. element displayed
			System.out.println("\n 10. Check if element is displayed/hidden \n");
			if (driver.findElement(By.id("displayed-text")).isDisplayed()) {
				test.pass("Element is displayed");
				//driver.findElement(By.id("hide-textbox")).click();
				if (!driver.findElement(By.id("displayed-text")).isDisplayed()) {
					test.pass("Element is hidden after clicking on hide button");
				}else {
					logFailureWithScreenshot(driver, "Element is not hidden after clicking on hide button", "elementclick_fail");
					//test.fail("Element is not hidden after clicking on hide button");
				}
			} else {
				test.fail("Element is hidden");
			}

			// 11. mouse over
			System.out.println("\n 10. Mouse hover \n");
			WebElement mouseHover = driver.findElement(By.id("mousehover"));
			scrollToElement(driver, mouseHover);
			Actions action = new Actions(driver);
			action.moveToElement(mouseHover).perform();
			test.pass("Mouse hover action performed successfully");
			driver.findElement(By.linkText("Top")).click();

			// 12. handling web table
			System.out.println("\n 11. Handling Web table \n");
			WebElement table = driver.findElement(By.xpath("//table[@class='table-display']"));
			scrollToElement(driver, table);
			// col count
			List<WebElement> tableHeader = driver.findElements(By.xpath("//table[@class='table-display']//th"));
			System.out.println("col count in webtable " + tableHeader.size());

			// To print all table data
			List<WebElement> rows = table.findElements(By.tagName("tr"));
			// row count
			System.out.println("row count in webtable " + rows.size());
			System.out.println("Display all elements in Web table \n");
			for (WebElement row : rows) {
				List<WebElement> cols = row.findElements(By.tagName("td"));

				{
					for (WebElement col : cols) {
						System.out.println(col.getText() + " | ");
					}
					System.out.println();
				}
			}

			// Iterate Table with Dynamic XPath
			System.out.println("\n Display all elements in Web table using Iterate Table with Dynamic XPath \n");
			for (int i = 2; i < rows.size(); i++) {
				// Get the number of cols in the current row
				List<WebElement> cols = driver
						.findElements(By.xpath("//table[@class='table-display']//tr[" + i + "]" + "//td"));
				for (int j = 1; j <= cols.size(); j++) {
					WebElement cell = driver.findElement(
							By.xpath("//table[@class='table-display']//tr[" + i + "]" + "//td[" + j + "]"));
					System.out.println(cell.getText());
				}
			}
			// web table fixed header

			// iframe

			driver.quit();
		} catch (Exception e) {
			String screenshotPath = captureScreenshot(driver, "failure_screenshot");
			test.fail("Test failed due to: " + e.getMessage()).addScreenCaptureFromPath(screenshotPath);
			driver.quit();
		} finally {
			// Write report
			extent.flush();
		}
	}

	// Screenshot helper method
	public static String captureScreenshot(WebDriver driver, String fileName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String destPath = System.getProperty("user.dir") + "/reports/" + fileName + ".png";
		try {
			FileUtils.copyFile(src, new File(destPath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destPath;
	}
	
	public static void logFailureWithScreenshot(WebDriver driver, String message, String filenamePrefix) {
	    String timestamp = String.valueOf(System.currentTimeMillis());
	    String screenshotPath = captureScreenshot(driver, filenamePrefix + "_" + timestamp);
	    test.fail(message).addScreenCaptureFromPath(screenshotPath);
	}

}
