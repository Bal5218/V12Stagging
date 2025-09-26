package utilities;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

public class GenericUtility {

	public static void autoSuggestation() {
		 
	}
 
	public static int getRandomNumber() {
		Random random = new Random();
		int radnum = random.nextInt(5000);
		return radnum;
	}
 
	public static void clickConfirmButton(String locator) throws InterruptedException {
		int attempts = 0;
		int maxAttempts = 70; // Retry up to 3 times
 
		while (attempts < maxAttempts) {
			try {
				WebElement element1 = QaBrowser.driver.findElement(By.xpath(locator));
				JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
				js.executeScript("arguments[0].click()", element1);
 
				System.out.println("Clicked Confirm button successfully.");
				break; // Exit loop if click is successful
			} catch (ElementClickInterceptedException e) {
				attempts++;
				System.out.println("Attempt " + attempts + " failed: ElementClickInterceptedException caught.");
				e.printStackTrace();
				Thread.sleep(2000); // wait 2 seconds before retrying
				if (attempts == maxAttempts) {
					System.out.println("Max attempts reached. Could not click the Confirm button.");
					throw e; // rethrow exception after max attempts
				}
			}
		}
	}
 
	public static void clickConfirmButtonwithpassingvalue(String locator, String value) throws InterruptedException {
		int attempts = 0;
		int maxAttempts = 3; // Retry up to 3 times
 
		while (attempts < maxAttempts) {
			try {
				WebElement A = QaBrowser.driver.findElement(By.xpath(locator));
 
				A.click();
				Thread.sleep(3000);
				A.clear();
				Thread.sleep(2000);
				A.sendKeys(value);
				System.out.println("Clicked Confirm button successfully.");
				break; // Exit loop if click is successful
			} catch (ElementClickInterceptedException e) {
				attempts++;
				System.out.println("Attempt " + attempts + " failed: ElementClickInterceptedException caught.");
				if (attempts == maxAttempts) {
					System.out.println("Max attempts reached. Could not click the Confirm button.");
					throw e; // rethrow exception after max attempts
				}
 
			}
		}
	}
 
	public static void handleMultipleSuggestation(String locator, String value) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
			if (suggest.equalsIgnoreCase(value)) {
				Thread.sleep(3000);
				suggestation.click();
				break;
			}
		}
 
	}
 
	public static void handleMultipleSuggestationcheckbox(String locator, String value) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
			if (suggest.equalsIgnoreCase(value)) {
				Thread.sleep(3000);
				suggestation.click();
				suggestation.click();
				break;
			}
		}
 
	}
 
	public static boolean displayElement(String Loactor) throws Throwable {
 
		try {
			WebElement addNowButton = QaBrowser.driver.findElement(By.xpath(Loactor));
			if (addNowButton.isDisplayed()) {
 
				return true;
 
			} else {
				return false;
			}
 
		} catch (NoSuchElementException e) {
			return false;
		}
	}
 
	public static boolean displayElement1(String Locator1, String Licator2) throws Throwable {
 
		try {
 
			if (QaBrowser.driver.findElement(By.xpath(Locator1)).isDisplayed()) {
 
				return true;
 
			} else if (QaBrowser.driver.findElement(By.xpath(Licator2)).isDisplayed()) {
				return true;
			} else {
				return false;
			}
 
		} catch (NoSuchElementException e) {
			return false;
		}
	}
 
	public static void handleMultipleSuggestation2(String locator, String value, String NoExtras) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
		int expectedCount = Integer.parseInt(NoExtras);
 
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
			for (int i = 1; i <= expectedCount; i++) {
				String[] tN = value.split(",");
				String b = tN[i - 1];
 
				if (suggest.equalsIgnoreCase(b)) {
					Thread.sleep(3000);
					suggestation.click();
					break;
				}
			}
 
		}
	}
 
	public static void handleMultipleSuggestation21(String locator, String corporateBranch, String noExtras) {
		// TODO Auto-generated method stub
 
	}
 
	public static void handleActionClassMethod() {
		Actions action = new Actions(QaBrowser.driver);
		action.doubleClick().perform();
	}
 
	public static void handleMoveToElement(String Locator) {
		WebElement web = QaBrowser.driver.findElement(By.xpath(Locator));
		Actions action = new Actions(QaBrowser.driver);
		action.moveToElement(web).click().perform();
	}
 
	public static void handleMultipleSuggestation3(String locator, String value, String NoExtras) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
		int expectedCount = Integer.parseInt(NoExtras);
 
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
			for (int i = 1; i <= expectedCount; i++) {
				String[] tN = value.split(",");
				String b = tN[i - 1];
 
				if (suggest.contains(b)) {
					Thread.sleep(3000);
 
					suggestation.click();
 
					break;
				}
 
			}
 
		}
 
	}
	
	public static void handleMultipleSuggestation4(String locator, String value, String NoExtras) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
		int expectedCount = Integer.parseInt(NoExtras);
 
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
			for (int i = 1; i <= expectedCount; i++) {
				String[] tN = value.split(",");
				String b = tN[i - 1];
 
				if (suggest.contains(b)) {
					Thread.sleep(3000);
					suggestation.click();
					break;
				}
			}
 
		}
	}
 
	public static void handleMultipleSuggestation6(String locator, String value) throws Throwable {
		List<WebElement> list_Of_Suggesation = QaBrowser.driver.findElements(By.xpath(locator));
		Thread.sleep(2000);
 
		for (WebElement suggestation : list_Of_Suggesation) {
			String suggest = suggestation.getText();
			System.out.println(suggest);
 
			if (suggest.contains(value)) {
				Thread.sleep(5000);
				WebElement element1 = QaBrowser.driver.findElement(By.xpath(locator));
				JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
				js.executeScript("arguments[0].click()", element1);
				suggestation.click();
				break;
			}
		}
 
	}
 
	public static void handleMultipleSuggestation7(String locator, String value, String NoExtras) throws Throwable {
		List<WebElement> list_Of_Suggestions = QaBrowser.driver.findElements(By.xpath(locator));
		int expectedCount = Integer.parseInt(NoExtras);
 
		String[] tN = value.split(",");
		if (tN.length < expectedCount) {
			throw new IllegalArgumentException("Not enough values provided for expected count.");
		}
 
		for (WebElement suggestion : list_Of_Suggestions) {
			String suggest = suggestion.getText();
			System.out.println(suggest);
 
			for (int i = 0; i < expectedCount; i++) {
				String b = tN[i];
				if (suggest.contains(b)) {
					suggestion.click();
					// break;
					return; // Exit after first match and click
				}
			}
		}
	}
 
	public static void handleMultipleSuggestation9(String locator, String value, String NoExtras) throws Throwable {
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(10));
		List<WebElement> list_Of_Suggestions = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
 
		int expectedCount = Integer.parseInt(NoExtras);
		String[] tN = value.split(",");
 
		if (tN.length < expectedCount) {
			throw new IllegalArgumentException("Not enough values provided for expected count.");
		}
 
		for (WebElement suggestion : list_Of_Suggestions) {
			String suggest = suggestion.getText();
			System.out.println(suggest);
 
			for (int i = 0; i < expectedCount; i++) {
				String b = tN[i];
				if (suggest.contains(b)) {
					// QaRobot.scrollPage(900);
 
					GenericUtility.scrollIntoView(suggestion);
					Thread.sleep(2000);
					wait.until(ExpectedConditions.elementToBeClickable(suggestion)).click();
					Thread.sleep(500);
					break; // Exit after first successful click
				}
			}
		}
	}
 
	public static void handleMultipleSuggestation10(String locator, String value, String NoExtras) throws Throwable {
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(10));
		int expectedCount = Integer.parseInt(NoExtras);
		String[] tN = value.split(",");
 
		if (tN.length < expectedCount) {
			throw new IllegalArgumentException("Not enough values provided for expected count.");
		}
 
		// Loop until one of the expected values is clicked or timeout occurs
		for (int attempt = 0; attempt < 3; attempt++) { // Retry mechanism
			try {
				List<WebElement> suggestions = wait
						.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
 
				for (WebElement suggestion : suggestions) {
					String suggestText = suggestion.getText();
					System.out.println("Suggestion: " + suggestText);
 
					for (int i = 0; i < expectedCount; i++) {
						String expectedValue = tN[i].trim();
						if (suggestText.contains(expectedValue)) {
							// Re-locate to avoid stale element
							WebElement freshElement = QaBrowser.driver
									.findElement(By.xpath(locator + "[contains(text(),'" + expectedValue + "')]"));
							wait.until(ExpectedConditions.elementToBeClickable(freshElement)).click();
							System.out.println("Clicked: " + expectedValue);
							return;
						}
					}
				}
 
			} catch (StaleElementReferenceException e) {
				System.out.println("StaleElementReferenceException caught. Retrying...");
				Thread.sleep(1000);
			}
		}
 
		System.out.println("No matching suggestion clicked.");
	}
 
	public static void scrollIntoView(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
 
	public static void handleMultipleSuggestation11(String locator, String value, String NoExtras) throws Throwable {
 
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(10));
		int expectedCount = Integer.parseInt(NoExtras);
		String[] tN = value.split(",");
 
		// Wait for suggestions to appear
		List<WebElement> list_Of_Suggestions = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
 
		int selectedCount = 0;
 
		for (WebElement suggestion : list_Of_Suggestions) {
			String suggestText = suggestion.getText().trim();
			System.out.println("Found Suggestion: " + suggestText);
 
			for (int i = 0; i < expectedCount; i++) {
				String expectedText = tN[i].trim();
 
				if (suggestText.contains(expectedText)) {
					GenericUtility.scrollIntoView(suggestion);
					wait.until(ExpectedConditions.elementToBeClickable(suggestion)).click();
					selectedCount++;
					Thread.sleep(500); // Let UI update
					break;
				}
			}
 
			if (selectedCount == expectedCount) {
				break; // Stop if all expected values are clicked
			}
		}
	}
 
	public static void scrollIntoView1(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
		js.executeScript("arguments[0].scrollIntoView(false);", element);
	}
 
	public static void selectDateInCalendarOneWay(String Day, String Month, String Year)
			throws Exception {
		Date date = new Date();
		DateFormat d = new SimpleDateFormat("dd-MM-yyyy");
		String NewDate = d.format(date);
		Date date1 = d.parse(NewDate);
		System.out.println(date1);
 
		String currentMonthNumber = "00";
		if (Month.equalsIgnoreCase("January")) {
			currentMonthNumber = "01";
		} else if (Month.equalsIgnoreCase("February")) {
			currentMonthNumber = "02";
		} else if (Month.equalsIgnoreCase("March")) {
			currentMonthNumber = "03";
		} else if (Month.equalsIgnoreCase("April")) {
			currentMonthNumber = "04";
		} else if (Month.equalsIgnoreCase("May")) {
			currentMonthNumber = "05";
		} else if (Month.equalsIgnoreCase("June")) {
			currentMonthNumber = "06";
		} else if (Month.equalsIgnoreCase("July")) {
			currentMonthNumber = "07";
		} else if (Month.equalsIgnoreCase("August")) {
			currentMonthNumber = "08";
		} else if (Month.equalsIgnoreCase("September")) {
			currentMonthNumber = "09";
		} else if (Month.equalsIgnoreCase("October")) {
			currentMonthNumber = "10";
		} else if (Month.equalsIgnoreCase("November")) {
			currentMonthNumber = "11";
		} else if (Month.equalsIgnoreCase("December")) {
			currentMonthNumber = "12";
		}
 
		Date date2 = d.parse(Day + "-" + Integer.parseInt(currentMonthNumber) + "-" + Year);
		System.out.println(date2);
 
		QaExtentReport.test.log(Status.INFO, "<b><i>Select Date  </i></b>" + Day + "-" + Month + "-" + Year);
//		QaBrowser.driver.findElement(By.xpath("//input[@id='txtFlightDepartureDate']")).clear();
 
		if (Integer.parseInt(Day) > 31) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "-" + Month + "-" + Year);
		}
 
		if (Month.equals("Feb") && Integer.parseInt(Day) > 28) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "/" + Month + "/" + Year);
		}
		Thread.sleep(5000);
		String monthYear = QaBrowser.driver.findElement(By.xpath("//span[@class='month']")).getText();
		String month = monthYear.split(" ")[0];
		String year = monthYear.split(" ")[1];
 
		if (date2.before(date1)) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "-" + Month + "-" + Year);
		} else {
			while (!(month.equals(Month) && year.equals(Year))) {
				WebElement Next = QaBrowser.driver.findElement(
						By.xpath("(//span[@class='mat-mdc-button-persistent-ripple mdc-fab__ripple'])[2]"));
				JavascriptExecutor js2 = (JavascriptExecutor) QaBrowser.driver;
				js2.executeScript("arguments[0].click()", Next);
//				QaBrowser.driver
//						.findElement(By.xpath("(//span[@class='mat-mdc-button-persistent-ripple mdc-fab__ripple'])[2]"))
//						.click();
				monthYear = QaBrowser.driver.findElement(By.xpath("//span[@class='month']")).getText();
				month = monthYear.split(" ")[0];
				year = monthYear.split(" ")[1];
			}
			QaBrowser.driver.findElement(By.xpath("//span[text()='" + Day + "']  ")).click();
//			
		}
	}
	
	
	public static void selectDateInCalendarOneWayBookingDate(String Day, String Month, String Year)
			throws ParseException, InterruptedException, Throwable, java.text.ParseException {
		Date date = new Date();
		DateFormat d = new SimpleDateFormat("dd-MM-yyyy");
		String NewDate = d.format(date);
		Date date1 = d.parse(NewDate);
		System.out.println(date1);
 
		String currentMonthNumber = "00";
		if (Month.equalsIgnoreCase("January")) {
			currentMonthNumber = "01";
		} else if (Month.equalsIgnoreCase("February")) {
			currentMonthNumber = "02";
		} else if (Month.equalsIgnoreCase("March")) {
			currentMonthNumber = "03";
		} else if (Month.equalsIgnoreCase("April")) {
			currentMonthNumber = "04";
		} else if (Month.equalsIgnoreCase("May")) {
			currentMonthNumber = "05";
		} else if (Month.equalsIgnoreCase("June")) {
			currentMonthNumber = "06";
		} else if (Month.equalsIgnoreCase("July")) {
			currentMonthNumber = "07";
		} else if (Month.equalsIgnoreCase("AUG")) {
			currentMonthNumber = "08";
		} else if (Month.equalsIgnoreCase("September")) {
			currentMonthNumber = "09";
		} else if (Month.equalsIgnoreCase("October")) {
			currentMonthNumber = "10";
		} else if (Month.equalsIgnoreCase("November")) {
			currentMonthNumber = "11";
		} else if (Month.equalsIgnoreCase("December")) {
			currentMonthNumber = "12";
		}
 
		Date date2 = d.parse(Day + "-" + Integer.parseInt(currentMonthNumber) + "-" + Year);
		System.out.println(date2);
 
		QaExtentReport.test.log(Status.INFO, "<b><i>Select Date  </i></b>" + Day + "-" + Month + "-" + Year);
//		QaBrowser.driver.findElement(By.xpath("//input[@id='txtFlightDepartureDate']")).clear();
 
		if (Integer.parseInt(Day) > 31) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "-" + Month + "-" + Year);
		}
 
		if (Month.equals("Feb") && Integer.parseInt(Day) > 28) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "/" + Month + "/" + Year);
		}
		Thread.sleep(5000);
		String monthYear = QaBrowser.driver.findElement(By.xpath("//div[@class='f-col custom-calendar-value']/b"))
				.getText();
		System.out.println(monthYear);
		String month = monthYear.split(" ")[0];
		String year = monthYear.split(" ")[1];
 
		if (date2.before(date1)) {
			System.out.println("Invalid date provided " + Day + "-" + Month + "-" + Year);
			QaExtentReport.test.log(Status.FAIL,
					"<b><i>Invalid date provided  </i></b>" + Day + "-" + Month + "-" + Year);
			throw new Exception("Invalid date provided " + Day + "-" + Month + "-" + Year);
		} else {
			while (!(month.equals(Month) && year.equals(Year))) {
				WebElement Next = QaBrowser.driver.findElement(By.xpath("(//div[@class='nav-button'])[2]/button"));
				JavascriptExecutor js2 = (JavascriptExecutor) QaBrowser.driver;
				js2.executeScript("arguments[0].click()", Next);
//				QaBrowser.driver
//						.findElement(By.xpath("(//span[@class='mat-mdc-button-persistent-ripple mdc-fab__ripple'])[2]"))
//						.click();
				monthYear = QaBrowser.driver.findElement(By.xpath("//div[@class='f-col custom-calendar-value']/b"))
						.getText();
				month = monthYear.split(" ")[0];
				year = monthYear.split(" ")[1];
			}
			QaBrowser.driver.findElement(By.xpath("//div[text()='" + Day + "']  ")).click();
//			
		}
	}
 
	public static void clickConfirmButtonwithpassingvalueMultisuggestation(String locator1, String value,
			String locator2, String value2) throws Throwable {
		int attempts = 0;
		int maxAttempts = 3; // Retry up to 3 times
 
		while (attempts < maxAttempts) {
			try {
				WebElement A = QaBrowser.driver.findElement(By.xpath(locator1));
 
				A.click();
				Thread.sleep(3000);
				A.clear();
				Thread.sleep(2000);
				A.sendKeys(value);
				System.out.println("Clicked Confirm button successfully.");
				GenericUtility.handleMultipleSuggestation10(locator2, value2);
				break; // Exit loop if click is successful
			} catch (ElementClickInterceptedException e) {
				attempts++;
				System.out.println("Attempt " + attempts + " failed: ElementClickInterceptedException caught.");
				if (attempts == maxAttempts) {
					System.out.println("Max attempts reached. Could not click the Confirm button.");
					throw e; // rethrow exception after max attempts
				}
 
			}
		}
	}
 
	public static void deSelectAllRadioButton() {
 
		// Use JavaScript to uncheck all radio buttons
		JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
		js.executeScript("document.querySelectorAll('input[type=radio]').forEach(r => r.checked = false);");
 
		// Optional: Add a delay to observe result
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
		}
 
	}
 
	public static void deSelectAllCheckBox(String xpath) {
 
		JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
 
		// Find all checkbox elements
		List<WebElement> checkboxes = QaBrowser.driver.findElements(By.xpath(xpath));
 
		for (WebElement checkbox : checkboxes) {
			// Check if selected
			if (checkbox.isSelected()) {
				// Use JavaScript to click (deselect)
				js.executeScript("arguments[0].click();", checkbox);
			}
 
		}
 
	}
 
	public static void elementToBeClickable(String xpath) {
 
		// Create WebDriverWait instance
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(20));
 
		// Define locator
		By buttonLocator = By.xpath(xpath);
 
		// Wait until the element is clickable
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buttonLocator));
 
		// Now you can click the button
		button.click();
 
	}
 
	public static void elementToBeVisibleAndClickable(String xpath) {
		// Create WebDriverWait instance
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(30));
		By locator = By.xpath(xpath);
 
		// 1. Wait for presence in the DOM
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
 
		// 2. Wait for visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
 
		// 3. Wait for clickability
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
 
		// Now interact
		JavascriptExecutor js3 = (JavascriptExecutor) QaBrowser.driver;
		js3.executeScript("arguments[0].click()", element);
		// element.click();
 
	}
 
	public static void elementToBePresent(String xpath) {
		// Create WebDriverWait instance
		WebDriverWait wait = new WebDriverWait(QaBrowser.driver, Duration.ofSeconds(30));
		By locator = By.xpath(xpath);
 
		// 1. Wait for presence in the DOM
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
 
		// 2. Wait for visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
 
//		// 3. Wait for clickability
//		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
//
//		// Now interact
//		JavascriptExecutor js3 = (JavascriptExecutor) QaBrowser.driver;
//		js3.executeScript("arguments[0].click()", element);
//		// element.click();
 
	}
	public static void handleMultipleSuggestation10(String locator, String value) throws Throwable {
	    // Wait a bit for suggestions to load (if necessary)
	    Thread.sleep(2000); // Ideally replace with WebDriverWait
 
	    // Find all suggestions using the provided locator
	    List<WebElement> listOfSuggestions = QaBrowser.driver.findElements(By.xpath(locator));
 
	    for (WebElement suggestion : listOfSuggestions) {
	        String suggestText = suggestion.getText();
	        System.out.println("Found suggestion: " + suggestText);
 
	        if (suggestText.contains(value)) {
	            // Scroll and click the matching suggestion
	            JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
	            js.executeScript("arguments[0].scrollIntoView(true);", suggestion);
	            js.executeScript("arguments[0].click();", suggestion);
	            break;
	        }
	    }
	}
	public static void clickConfirmButtonwithPassingValue1(String locator, String value) throws Exception {
	    int attempts = 0;
	    int maxAttempts = 30;
 
	    while (attempts < maxAttempts) {
	        try {
	            WebElement element = QaBrowser.driver.findElement(By.xpath(locator));
 
	            try {
	                element.click(); // Try regular click
	            } catch (ElementClickInterceptedException e) {
	                // Fallback to JS click
	                System.out.println("ElementClickInterceptedException: Falling back to JavaScript click.");
	                JavascriptExecutor js = (JavascriptExecutor) QaBrowser.driver;
	                js.executeScript("arguments[0].click();", element);
	            }
 
	            Thread.sleep(2000);
	            element.clear();
	            Thread.sleep(1000);
	            element.sendKeys(value);
 
	            System.out.println("Clicked and entered value successfully.");
	            break; // Exit loop on success
 
	        } catch (Exception e) {
	            attempts++;
	            System.out.println("Attempt " + attempts + " failed: " + e.getMessage());
 
	            if (attempts == maxAttempts) {
	                System.out.println("Max attempts reached. Could not complete the action.");
	                throw e;
	            }
 
	            Thread.sleep(2000); // Wait before retrying
	        }
	    }
	}
 
}
	


