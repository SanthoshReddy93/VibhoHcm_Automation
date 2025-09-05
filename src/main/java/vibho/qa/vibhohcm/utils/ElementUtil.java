package vibho.qa.vibhohcm.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.factory.DriverFactory;

public class ElementUtil {

	private WebDriver driver;
	private JavaScriptUtil jsUtil;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		jsUtil=new JavaScriptUtil(driver);
	}

	public WebElement getElement(By locator) {
		WebElement element = driver.findElement(locator);
		if(Boolean.parseBoolean(DriverFactory.highlight)) {
			jsUtil.flash(element);
		}
		return element;
	}

	public WebElement getElement(By locator, int timeOut) {
		return waitForElementVisible(locator, timeOut);
	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public void doSendKeys(By locator, String value) {
		WebElement element = getElement(locator);
		element.clear();
		element.sendKeys(value);
	}

	public void doActionsSendKeys(By locator, String value) {
		Actions act = new Actions(driver);
		act.sendKeys(getElement(locator), value).build().perform();
	}

	public void doClick(By locator) {
		getElement(locator).click();
	}

	public void doClickAfterElementClickable(By locator, int timeOut) {
		int attempts = 0;
		boolean clicked = false;
		while (attempts < 3) {
			try {
				waitForElementToBeClickable(timeOut, locator);
				waitForElementVisible(locator, timeOut);
				waitForElementToBeClickable(timeOut, locator);
				doActionsClick(locator);
				clicked = true;
				break;
			}
			catch (StaleElementReferenceException e) {
				System.out.println("it is from stale element");

			}
			catch (NoSuchElementException e) {
				System.out.println("it is no such element exception");
				this.doclickUsingJavaScript(locator);
				clicked = true;
				break;

			}
			catch (TimeoutException e) {
				System.out.println("it is time out element exception");
				this.doclickUsingJavaScript(locator);
				clicked = true;
				break;
			}
			catch(ElementClickInterceptedException e) {
				System.out.println("is is element click intercept exception");
				this.doclickUsingJavaScript(locator);
				clicked = true;
				break;
			}

			attempts++;
		};
	}


	public String getTextAfterElementPresenceVisible(By locator, int timeOut) {
		int attempts = 0;
		String elementText = "";
		while (attempts < 3) {
			try {
				waitForElementPresence(locator, timeOut);
				waitForElementVisible(locator, timeOut);
				elementText = driver.findElement(locator).getText();
				break;
			} catch (StaleElementReferenceException e) {
				System.out.println("Caught StaleElementReferenceException: " + e.getMessage());
				try {
					elementText = getElementTextUsingJavaScript(locator);
					break;
				}
				catch(StaleElementReferenceException ex) {
					try {
						elementText=getElementTextUsingJavaScript(locator);
						break;
					}
					catch(StaleElementReferenceException ey){
						try {
							elementText=getElementTextUsingJavaScript(locator);
							break;
						}
						catch(StaleElementReferenceException ez) {
							System.out.println("it is from last step of stale");
						}
					}
				}
			}catch (NoSuchElementException e) {
				System.out.println("Caught NoSuchElementException: " + e.getMessage());
				break;
			} catch (TimeoutException e) {
				System.out.println("Caught TimeoutException: " + e.getMessage());
				elementText = getElementTextUsingJavaScript(locator);
				break;
			} 
			catch (Exception e) {
				System.out.println("Caught an unexpected exception: " + e.getMessage());
			}
			attempts++;
		}
		return elementText;
	}

	public String getElementTextUsingJavaScript(By locator) {
		WebElement element = driver.findElement(locator);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (String) js.executeScript("return arguments[0].innerText;", element);
	}


	public boolean isElementDisplaydHandleStaleException(By locator, int timeOut) {
		int attempts = 0;
		while (attempts < 3) {
			try {
				return getElement(locator).isDisplayed();
			} catch (StaleElementReferenceException e) {
				System.out.println("Caught StaleElementReferenceException: " + e.getMessage());
			}
			attempts++;
		}
		return false;  // Return false if element is not found or not displayed after retries
	}


	//	public void doJavescriptClickAfterElementPresenceVisibleClickable(By locator, int timeOut) {
	//		int attempts = 0;
	//		boolean clicked = false;
	//		while (attempts < 3) {
	//			try {
	//				waitForElementPresence(locator, timeOut);
	//				waitForElementVisible(locator, timeOut);
	//				waitForElementToBeClickable(timeOut, locator);
	//				((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(locator));
	//				clicked = true;
	//				break;
	//			}
	//			catch (StaleElementReferenceException e) {
	//				System.out.println("it is from stale element");
	//			}
	//			catch (NoSuchElementException e) {
	//				System.out.println("it is no such element exception");
	//
	//			}
	//			catch (TimeoutException e) {
	//				System.out.println("it is time out element exception");
	//			}
	//			catch(ElementClickInterceptedException e) {
	//				System.out.println("is is element click intercept exception");
	//			}
	//			attempts++;
	//		};
	//	}

	public void doclickUsingJavaScript(By locator) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(locator));
	}

	public void doActionsClick(By locator) {
		Actions act = new Actions(driver);
		act.click(getElement(locator)).build().perform();
	}

	public String doElementGetText(By locator) {
		return getElement(locator).getText();
	}

	public boolean doElementIsDisplayed(By locator) {
		return getElement(locator).isDisplayed();
	}

	public String getElementAttribute(By locator, String attrName) {
		return getElement(locator).getAttribute(attrName);
	}

	public void getElementAttributes(By locator, String attrName) {
		List<WebElement> eleList = getElements(locator);
		for (WebElement e : eleList) {
			String attrVal = e.getAttribute(attrName);
			System.out.println(attrVal);
		}
	}

	public int getTotalElementsCount(By locator) {
		int eleCount = getElements(locator).size();
		System.out.println("total elements for : " + locator + "--->" + eleCount);
		return eleCount;
	}

	public List<String> getElementsTextList(By locator) {
		List<String> eleTextList = new ArrayList<String>();// size=0
		List<WebElement> eleList = getElements(locator);
		for (WebElement e : eleList) {
			String text = e.getText();
			eleTextList.add(text);
		}
		return eleTextList;
	}

	// *************************Select based drop down utils****************//

	public void doSelectDropDownByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public void doSelectDropDownByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}

	public void doSelectDropDownByVisibleText(By locator, String text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(text);
	}

	public List<WebElement> getDropDownOptionsList(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions();
	}

	public List<String> getDropDownOptionsTextList(By locator) {
		List<WebElement> optionsList = getDropDownOptionsList(locator);
		List<String> optionsTextList = new ArrayList<String>();
		for (WebElement e : optionsList) {
			String text = e.getText();
			optionsTextList.add(text);
		}
		return optionsTextList;
	}

	public void selectDropDownValue(By locator, String expValue) {
		List<WebElement> optionsList = getDropDownOptionsList(locator);
		for (WebElement e : optionsList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(expValue)) {
				e.click();
				break;
			}
		}
	}

	public int getTotalDropDownOptions(By locator) {
		int optionsCount = getDropDownOptionsList(locator).size();
		System.out.println("total options ==> " + optionsCount);
		return optionsCount;
	}

	public String selectDropDownIndexByRandomlyExcludingZeroIndex(By locator) {
		Select dropdown = new Select(getElement(locator));

		// Get all options
		List<WebElement> options = dropdown.getOptions();
		// Generate a random index
		Random random = new Random();
		int randomIndex = 1+random.nextInt(options.size()-1);
		// Select the option at the random index
		dropdown.selectByIndex(randomIndex);
		// Return the value of the selected option
		WebElement selectedOption = dropdown.getFirstSelectedOption();
		return selectedOption.getText();
	}

	public String selectDropDownIndexByRandomlyExcludingZeroAndOneIndex(By locator) {
		Select dropdown = new Select(getElement(locator));

		// Get all options
		List<WebElement> options = dropdown.getOptions();
		// Generate a random index
		Random random = new Random();
		int randomIndex = 2+random.nextInt(options.size()-2);
		// Select the option at the random index
		dropdown.selectByIndex(randomIndex);
		// Return the value of the selected option
		WebElement selectedOption = dropdown.getFirstSelectedOption();
		return selectedOption.getText();
	}

	public String selectDropDownIndexByRandomlyIncludingZeroIndex(By locator) {
		Select dropdown = new Select(getElement(locator));

		// Get all options
		List<WebElement> options = dropdown.getOptions();
		// Generate a random index
		Random random = new Random();
		int randomIndex =random.nextInt(options.size());
		// Select the option at the random index
		dropdown.selectByIndex(randomIndex);
		// Return the value of the selected option
		WebElement selectedOption = dropdown.getFirstSelectedOption();
		return selectedOption.getText();
	}
	//select employee by visible text (pravallika)
	public String selectDropDownByVisibleText(By locator,String value) {
		Select dropdown = new Select(getElement(locator));
		dropdown.selectByVisibleText(value);
		return value;
		
	}
	//select table cell value by visible text (pravallika)
//		public String getSingleRowTableCellValue(By locator,String value) {
//			WebElement tableRow=locator.findElements(By.tagName("tr"));
//			List<WebElement> cells=tableRow.findElements(By.tagName("td"));
//			value=cells.get(2).getText();
//			
//			return value;
//			
//		}
		
		public String getSingleRowTableCellValue(By locator, int rowIndex, int cellIndex) {
		    // Assuming locator finds the table element, not a row directly
		    WebElement table = driver.findElement(locator);
		    
		    // Find all rows within the table
		    List<WebElement> rows = table.findElements(By.tagName("tr"));
		    
		    // Check if the requested row index is valid
//		    if (rowIndex >= rows.size()) {
//		        throw new IndexOutOfBoundsException("Row index " + rowIndex + " is greater than or equal to the number of rows.");
//		    }
		    
		    // Get the specific row
		    System.out.println(rows);
		    WebElement row = rows.get(rowIndex);
		    
		    // Find all cells within the row
		    List<WebElement> cells = row.findElements(By.tagName("td"));
		    
		    // Check if the requested cell index is valid
		    if (cellIndex >= cells.size()) {
		        throw new IndexOutOfBoundsException("Cell index " + cellIndex + " is greater than or equal to the number of cells in the row.");
		    }
		    
		    // Get the text of the specific cell
		    String cellValue = cells.get(cellIndex).getText();
		    
		    return cellValue;
		}
	
	
	public void doSearch(By suggListLocator, String suggName) {
		List<WebElement> suggList = getElements(suggListLocator);
		System.out.println(suggList.size());

		for (WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(suggName)) {
				e.click();
				break;
			}
		}
	}

	// ************************Wait Utils **********************//
	/**
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public WebElement waitForElementPresence(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * and visible. Visibility means that the element is not only displayed but also
	 * has a height and width that is greater than 0.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public WebElement waitForElementVisible(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	/**
	 * An expectation for checking that all elements present on the web page that
	 * match the locator are visible. Visibility means that the elements are not
	 * only displayed but also have a height and width that is greater than 0.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public List<WebElement> waitForElementsVisible(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	/**
	 * An expectation for checking that there is at least one element present on a
	 * web page.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public List<WebElement> waitForElementsPresence(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	/**
	 * 
	 * @param timeOut
	 * @return
	 */
	public Alert waitForAlertPresence(int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.alertIsPresent());
	}

	public String getAlertText(int timeOut) {
		return waitForAlertPresence(timeOut).getText();
	}

	public void acceptAlert(int timeOut) {
		waitForAlertPresence(timeOut).accept();
	}

	public void dismissAlert(int timeOut) {
		waitForAlertPresence(timeOut).dismiss();
	}

	public void alertSendKeys(int timeOut, String value) {
		waitForAlertPresence(timeOut).sendKeys(value);
	}

	public String waitForTitleContainsAndFetch(int timeOut, String titleFractionValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.titleContains(titleFractionValue));
		return driver.getTitle();
	}

	public String waitForTitleIsAndFetch(int timeOut, String titleValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.titleIs(titleValue));
		return driver.getTitle();
	}

	public String waitForURLContainsAndFetch(int timeOut, String urlFractionValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.urlContains(urlFractionValue));
		return driver.getCurrentUrl();
	}

	public String waitForURLIsAndFetch(int timeOut, String urlValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.urlToBe(urlValue));
		return driver.getCurrentUrl();
	}

	public boolean waitForURLContains(int timeOut, String urlFractionValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.urlContains(urlFractionValue));

	}

	public void waitForFrameAndSwitchToItByIDOrName(int timeOut, String idOrName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(idOrName));
	}

	public void waitForFrameAndSwitchToItByIndex(int timeOut, int frameIndex) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
	}

	public void waitForFrameAndSwitchToItByFrameElement(int timeOut, WebElement frameElement) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	}

	public void waitForFrameAndSwitchToItByFrameLoctor(int timeOut, By frameLocator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
	}

	/**
	 * An expectation for checking an element is visible and enabled such that you
	 * can click it.
	 * 
	 * @param timeOut
	 * @param locator
	 */
	public void clickWhenReady(int timeOut, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public WebElement waitForElementToBeClickable(int timeOut, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public void doClickWithActionsAndWait(int timeOut, By locator) {
		WebElement ele = waitForElementToBeClickable(timeOut, locator);
		Actions act = new Actions(driver);
		act.click(ele).build().perform();
	}

	public WebElement waitForElementPresenceWithFluentWait(int timeOut, int pollingTime, By locator) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeOut))
				.ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class)
				.pollingEvery(Duration.ofSeconds(pollingTime)).withMessage("...element is not found on the page....");

		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	public void waitForAlertWithFluentWait(int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeOut))
				.ignoring(NoAlertPresentException.class).pollingEvery(Duration.ofSeconds(pollingTime))
				.withMessage("...Alert is not found on the page....");

		wait.until(ExpectedConditions.alertIsPresent());

	}


	//	calender util 17-Jan-2022
	public void selectCalenderDate(String date) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String dateArray[]= date.split("-");
		String datevalue=dateArray[0];
		String yearvalue=dateArray[2];
		String Monthvalue=dateArray[1];
		Select year = new Select(driver.findElement(By.className("ui-datepicker-year")));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		year.selectByVisibleText(yearvalue);
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
		Select month = new Select(driver.findElement(By.className("ui-datepicker-month")));
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(5));
		month.selectByVisibleText(Monthvalue);
		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='"+datevalue+"']")).click();
	}


	public void selectZebraCalenderDate(By locator, String date) {
		String previousEmploymentYearMonthArray[]=date.split("-");
		String previousEmploymentMonth=previousEmploymentYearMonthArray[0];
		int previousEmploymentYear=Integer.parseInt(previousEmploymentYearMonthArray[1]);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();

		String yearArray[]=driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table/tbody/tr/td[@class='dp_caption']")).getText().split("-");
		int lowYear=Integer.parseInt(yearArray[0].trim());
		int highYear=Integer.parseInt(yearArray[1].trim());
		while(previousEmploymentYear<lowYear ||previousEmploymentYear>highYear) {
			if(previousEmploymentYear<lowYear) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='Zebra_DatePicker']/table/tbody/tr/td[@class='dp_previous']"))).click();
				lowYear=lowYear-12;
				highYear=highYear-12;
			}
			else if(previousEmploymentYear>highYear) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='Zebra_DatePicker']/table/tbody/tr/td[@class='dp_next']"))).click();
				lowYear=lowYear+12;
				highYear=highYear+12;
			}
		}
		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_yearpicker dp_body']/tr/td[text()='"+previousEmploymentYear+"']")).click();
		driver.findElement(By.xpath("//div[@class='Zebra_DatePicker']/table[@class='dp_monthpicker dp_body']/tr/td[text()='"+previousEmploymentMonth+"']")).click();
	}



	public void selectUiDatePickerCalenderDate(By locator, String date) {
		String[] dateArray = date.split("-");
		int dateGiven = Integer.parseInt(dateArray[0]);
		String monthGiven = dateArray[1];
		int yearGiven = Integer.parseInt(dateArray[2]);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();

		while (true) {
			String yearFromUi = driver.findElement(By.xpath("//div/span[@class='ui-datepicker-year']")).getText();
			int yearFromUi1 = Integer.parseInt(yearFromUi);

			if (yearGiven < yearFromUi1) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-handler='prev']"))).click();
			} else if (yearGiven > yearFromUi1) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-handler='next']"))).click();
			} else {
				break;
			}
		}

		String monthFromUi;
		int targetMonthIndex = Arrays.asList(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"}).indexOf(monthGiven);

		while (true) {
			monthFromUi = driver.findElement(By.xpath("//div/span[@class='ui-datepicker-month']")).getText();
			int currentMonthIndex = Arrays.asList(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"}).indexOf(monthFromUi);
			int diff = targetMonthIndex - currentMonthIndex;

			if (diff == 0) {
				break;
			}

			if (diff > 0) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-handler='next']"))).click();
			} else {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-handler='prev']"))).click();
			}
		}

		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='" + dateGiven + "']")).click();
	}
	
	//javascript scroll to view util

	public void scrollToViewElement(By locator) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(locator));

	}

	




}
