package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEmployeeChecksPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	//employee checks
	private By addEmployeeChecksButton=By.xpath("//span[text()='Add Employee Checks']");
	private By employeeNameAndCode=By.id("emp_id");
	private By itcCheckbox=By.xpath("//label[@for='itc']/preceding-sibling::input");
	private By criminalCheckbox=By.xpath("//label[@for='criminal']/preceding-sibling::input");
	private By educationalCheckbox=By.xpath("//label[@for='educational']/preceding-sibling::input");
	private By referenceCheckbox=By.xpath("//label[@for='references']/preceding-sibling::input");

	private By itcFileChooser=By.id("itcimage");
	private By criminalFileChooser=By.id("criminalimage");
	private By educationalFileChooser=By.id("educationalimage");
	private By referenceFileChooser=By.id("referenceimage");

	private By saveButton=By.xpath("//button[@value='Save']");
	private By saveAndAddNew=By.xpath("//button[@value='SaveNew']");
	private By cancelButton=By.xpath("//a[text()=' Cancel']");

	private By successMessage=By.xpath("//h2[text()='Employee Documents Saved Successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");
	
	private By updateSuccessMessage=By.xpath("//h2[text()='Other Document Updated Successfully..']");
	
	

	private By backButton=By.xpath("//span[text()='Back']/parent::a");
	
	private By yesButton=By.xpath("//button[text()='Yes']");
	
	private By editFileChooser=By.id("simage");
	private By updateButton=By.xpath("//button[text()=' Update']");


	//2. Create a page constructor
	public AdminEmployeeChecksPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementVisible(searchBar, AppConstants.DEFAULT_LONG_TIME_OUT ).sendKeys(searchKey);
	}

	@Step("...checking admin employee checks page url...")
	public boolean getAdminEmployeeChecksURL() {
		return eleUtil.waitForURLContains(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_EMPLOYEE_CHECKS_PAGE_URL_FRACTION_VALUE);
	}

	//add employee checks methods
	@Step("...clicking add employee checks button...")
	public void clickAddEmployeeCheckButton() {
		eleUtil.waitForElementPresence(this.addEmployeeChecksButton, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}

	@Step("...selecting employee by name...")
	public void selectEmployeeForEmployeeChecks(String employeeNameAndCode) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeNameAndCode, employeeNameAndCode);
	}

	@Step("...selecting employee by index randomly...")
	public String selectEmployeeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeNameAndCode);
	}
	@Step("...selecting employee by clicks...")
	public void selectEmployeeByClicks(String employeeNameAndCode) {
		eleUtil.getElement(By.xpath("(//span[@class='select2-selection__arrow'])[1]")).click();
		eleUtil.getElement(By.xpath("//li[@class='select2-results__option' and text() = '"+employeeNameAndCode+"']")).click();
	}

	@Step("...selecting itc document type checkbox...")
	public void selectITCDocumentTypeCheckbox() {
		try {
			WebElement label = driver.findElement(By.xpath("//label[@for='itc']"));
			label.click();

			WebElement checkbox = driver.findElement(By.id("itc"));
			checkbox.click();
		}
		catch(Exception e) {
			System.out.println("element not clicked itc found");
		}
		//		eleUtil.waitForElementPresence(this.itcCheckbox, AppConstants.DEFAULT_LONG_TIME_OUT);
		//		eleUtil.waitForElementToBeClickable( AppConstants.DEFAULT_LONG_TIME_OUT,this.itcCheckbox);
		//		eleUtil.doActionsClick(this.itcCheckbox);
	}

	@Step("...selecting criminal document type checkbox...")
	public void selectCriminalDocumentTypeCheckbox() {
		try {
			WebElement label = driver.findElement(By.xpath("//label[@for='criminal']"));
			label.click();

			WebElement checkbox = driver.findElement(By.id("criminal"));
			checkbox.click();
		}
		catch(Exception e) {
			System.out.println("element not clicked criminal found");
		}
		//		eleUtil.waitForElementPresence(this.criminalCheckbox, AppConstants.DEFAULT_LONG_TIME_OUT);
		//		eleUtil.waitForElementToBeClickable( AppConstants.DEFAULT_LONG_TIME_OUT,this.criminalCheckbox);
		//		eleUtil.doActionsClick(this.criminalCheckbox);
	}

	@Step("...selecting Educational document type checkbox...")
	public void selectEducationalDocumentTypeCheckbox() {
		try {
			WebElement label = driver.findElement(By.xpath("//label[@for='educational']"));
			label.click();

			WebElement checkbox = driver.findElement(By.id("educational"));
			checkbox.click();
		}
		catch(Exception e) {
			System.out.println("element not clicked educational found");
		}
		//		eleUtil.waitForElementPresence(this.educationalCheckbox, AppConstants.DEFAULT_LONG_TIME_OUT);
		//		eleUtil.waitForElementToBeClickable( AppConstants.DEFAULT_LONG_TIME_OUT,this.educationalCheckbox);
		//		eleUtil.doActionsClick(this.educationalCheckbox);
	}

	@Step("...selecting Reference document type checkbox...")
	public void selectRefernecesDocumentTypeCheckbox() {

		try {
			WebElement label = driver.findElement(By.xpath("//label[@for='references']"));
			label.click();

			WebElement checkbox = driver.findElement(By.id("references"));
			checkbox.click();
		}
		catch(Exception e) {
			System.out.println("element not clicked references found");
		}
		//		eleUtil.waitForElementPresence(this.referenceCheckbox, AppConstants.DEFAULT_LONG_TIME_OUT);
		//		eleUtil.waitForElementToBeClickable( AppConstants.DEFAULT_LONG_TIME_OUT,this.referenceCheckbox);
		//		eleUtil.doActionsClick(this.referenceCheckbox);
	}

	@Step("...choosing itc document...")
	public void choosingITCFileOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.itcFileChooser);
		eleUtil.waitForElementPresence(this.itcFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.itcFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/employee checks/"+fileName);
	}

	@Step("...choosing criminal document...")
	public void choosingCriminalFileOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.criminalFileChooser);
		eleUtil.waitForElementPresence(this.criminalFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.criminalFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/employee checks/"+fileName);
	}

	@Step("...choosing educational document...")
	public void choosingEducationalFileOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.educationalFileChooser);
		eleUtil.waitForElementPresence(this.educationalFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.educationalFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/employee checks/"+fileName);
	}

	@Step("...choosing reference document...")
	public void choosingReferenceFileOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.referenceFileChooser);
		eleUtil.waitForElementPresence(this.referenceFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.referenceFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/employee checks/"+fileName);
	}


	@Step("...clicking Save button...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.doClick(this.saveButton);
	}

	@Step("...clicking Save and new button...")
	public void clickSaveAndNewButton() {
		eleUtil.scrollToViewElement(this.saveAndAddNew);
		eleUtil.doClick(this.saveAndAddNew);
	}

	@Step("...clicking Cancel button...")
	public void clickCancelButton() {
		eleUtil.scrollToViewElement(this.cancelButton);
		eleUtil.doClick(this.cancelButton);
	}

	@Step("...checking success message is displayed text after employee checks added...")
	public boolean isSuccessMessageDisplayedAfterEmployeeChecksAdded() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after employee checks added");
			return false;
		}
	}
	
	@Step("...checking success message is displayed text after employee checks updated...")
	public boolean isSuccessMessageDisplayedAfterEmployeeChecksUpdated() {
		try {
			return eleUtil.getElement(this.updateSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("sucess message is not displayed after employee checks updated");
			return false;
		}
	}
	@Step("...clicking Ok button...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.doClick(this.okButton);
	}

	//td[text()='S A (DEV24)']/following-sibling::td/a[text()=' View All']

	@Step("...clicking View All button for corresponding employee...")
	public void clickViewAllButton(String employeeCode) throws InterruptedException {
//		Thread.sleep(10000);

		By locator=By.xpath("//td[contains(text(),'"+employeeCode+"')]/following-sibling::td/a[text()=' View All']");
		eleUtil.doClickAfterElementClickable(locator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
//		eleUtil.doActionsClick(locator);
//		int attempts = 0;
//		boolean clicked = false;
//		while (attempts < 3) {
//			try {
//				eleUtil.waitForElementPresence(By.xpath("//td[text()='"+employeeNameAndId+"']/following-sibling::td/a[text()=' View All']"), AppConstants.DEFAULT_LONG_TIME_OUT);
//				eleUtil.waitForElementVisible(By.xpath("//td[text()='"+employeeNameAndId+"']/following-sibling::td/a[text()=' View All']"), AppConstants.DEFAULT_LONG_TIME_OUT);
//				//eleUtil.scrollToViewElement(By.xpath("//td[text()='"+employeeNameAndId+"']/following-sibling::td/a[text()=' View All']"));
//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("//td[text()='"+employeeNameAndId+"']/following-sibling::td/a[text()=' View All']"));
//				eleUtil.doActionsClick(By.xpath("//td[text()='"+employeeNameAndId+"']/following-sibling::td/a[text()=' View All']"));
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
//			attempts++;
//		}

	}

	@Step("...clicking dropdown menu and edit button for corresponding employee check that added earlier...")
	public void clickDropdownMenuAndEditButton(String documentType, String todayDate) throws InterruptedException {
		By dropdownLocator=By.xpath("(//td/following-sibling::td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"'])[1]");
		By editLocator=By.xpath("(//td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"']/following-sibling::td/div/div/button/following-sibling::div/a/following-sibling::button[text()='Edit'])[1]");
		eleUtil.doClickAfterElementClickable(dropdownLocator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClickAfterElementClickable(editLocator, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
//		Thread.sleep(5000);
//		eleUtil.doActionsClick(dropdownLocator);
//		Thread.sleep(5000);
//		eleUtil.doclickUsingJavaScript(editLocator);
//		int attempts = 0;
//		boolean clicked = false;
//		while (attempts < 3) {
//			try {
//				eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td/following-sibling::td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"'])[1]"));
//				eleUtil.doActionsClick(By.xpath("(//td/following-sibling::td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"'])[1]"));
//				eleUtil.doclickUsingJavaScript(By.xpath("(//td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"']/following-sibling::td/div/div/button/following-sibling::div/a/following-sibling::button[text()='Edit'])[1]"));
//
//				//eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, By.xpath("(//td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"']/following-sibling::td/div/div/button/following-sibling::div/a/following-sibling::button[text()='Edit'])[1]"));
//				//eleUtil.doClick(By.xpath("(//td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"']/following-sibling::td/div/div/button/following-sibling::div/a/following-sibling::button[text()='Edit'])[1]"));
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
//			attempts++;
//		}

	}
	//td[text()='IGFJAYZP (DEV91)']/following-sibling::td[text()='itc']/following-sibling::td[text()='02-Jul-2024']
	@Step("...checking employee checks is added after employee checks added...")
	public boolean isEmployeeChecksAdded( String documentType, String todayDate) {
		try {
			return eleUtil.getElement(By.xpath("//td/following-sibling::td[text()='"+documentType+"']/following-sibling::td[text()='"+todayDate+"']"),AppConstants.DEFAULT_LONG_TIME_OUT).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after employee created");
			return false;
		}
	}

	@Step("... clicking back button on top...")
	public void clickBackButton() {
		eleUtil.doClick(this.backButton);
	}
	@Step("... clicking yes button ...")
	public void clickYesButton() {
		eleUtil.doClick(this.yesButton);
	}
	
	@Step("...choosing edit document...")
	public void choosingEditFileOfEmployee(String fileName){
		eleUtil.scrollToViewElement(this.editFileChooser);
		eleUtil.waitForElementPresence(this.editFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).clear();
		eleUtil.waitForElementPresence(this.editFileChooser, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/employee checks/"+fileName);
	}
	@Step("... clicking update button ...")
	public void clickUpdateButton() {
		eleUtil.doClick(this.updateButton);
	}



}
