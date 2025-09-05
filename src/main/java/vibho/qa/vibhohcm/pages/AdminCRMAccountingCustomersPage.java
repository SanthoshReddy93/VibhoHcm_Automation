package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminCRMAccountingCustomersPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private AdminAttendancePage adminAttandancePage;

	private By newCustomerButton=By.xpath("//button[contains(text(),'New')]");
	private By firstName=By.xpath("//input[@type='text']");//className("primary-first-name");//By.xpath("//label[contains(text(),'First Name *')]");
	private By email=By.xpath("//input[@type='email']");//By.xpath("//span[contains(text(),'Customer Email *')]");
	private By selectCurrency=By.xpath("//div[contains(text(),'Select Currency *')]");
	private By currencyList=By.xpath("//button[@class='term-button']");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By newCustomerSucessMsg=By.xpath("//div[contains(text(),'Customer added success')]");
	private By quotesTab=By.xpath("//li[text()='Quotes']");
	private By invoicesTab=By.xpath("//li[text()='Invoices']");
	private By expensesTab=By.xpath("//li[text()='Expenses']");
	private By recurringInvoiceTab=By.xpath("//li[text()='Recurring Invoice']");
	private By edit =By.xpath("//div[text()='Edit']");
	private By title=By.xpath("//div[@class='peep-peep']");
	private By updateCustomerSucessMsg=By.xpath("//div[contains(text(),'Customer update success')]");
	private By support=By.xpath("//button[text()='Support']");
	private By fullNameValue=By.xpath("//input[@id='input-with-sx' and @placeholder='Enter fullname']");
	private By supportCompay=By.xpath("//input[@id='input-with-sx' and @placeholder='Enter company']");
	private By supportEmail=By.xpath("//input[@id='input-with-sx' and @placeholder='Enter your email']");
	private By helpTopic=By.xpath("//div[@id='demo-simple-select']");
	private By helpTopicList=By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']//li");
	private By subject =By.xpath("//input[@id='input-with-sx' and @placeholder='Enter summary of issue']");
	private By prioritySupport=By.xpath("(//div[@id='demo-simple-select'])[2]");
	private By priorityList=By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']//li");
	private By submitSupport=By.xpath("//button[text()=' Submit']");
	private By supportSucessMsg=By.xpath("//div[contains(text(),'success')]");

	//2. Create a page constructor
	public AdminCRMAccountingCustomersPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	@Step("..... Click on new customer button  ......")
	public void clickOnNewCustomer() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.waitForElementPresence(this.newCustomerButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(newCustomerButton);
	}

	@Step("....insert the first name....")
	public void enterFristName(String name) throws InterruptedException {
		//Thread.sleep(5000);
		//eleUtil.waitForElementPresence(this.firstName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(firstName, name);
	}
	@Step("....insert the email....")
	public void enterEmail(String emailAddress) {
		//eleUtil.waitForElementPresence(this.email, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(email, emailAddress);
	}
	@Step("..... Click on save button  ......")
	public void clickOnSave() {
		//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}

	@Step("..get the list of currency....")
	public void listOfCurrencey() throws InterruptedException {
		//			eleUtil.waitForElementPresence(this.stageClick, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//			eleUtil.scrollToViewElement(this.stageClick);
		eleUtil.doClick(selectCurrency);
		Thread.sleep(3000);
		List<WebElement> elements=eleUtil.getElements(currencyList);
		int size=elements.size();
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//button[@class='term-button'])["+randomNumberlatest+"]"));
	}

	@Step("... checking success message displayed creating a new customer....")
	public boolean isSuccessMessageDisplayedAfterCreateCustomer() throws InterruptedException {
		try {
			Thread.sleep(2000);
			return eleUtil.getElement(this.newCustomerSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}

	@Step("..... Click on edit button  ......")
	public void clickOnEdit() {
		//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(edit);
	}
	@Step("..... select  title  ......")
	public void selectTitle() {
		//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(title);
		int size=5;
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//div[@class='cirrus-tee']//button)["+randomNumberlatest+"]"));
	}
	@Step("... checking success message displayed update a new customer....")
	public boolean isSuccessMessageDisplayedAfterUpdateCustomer() throws InterruptedException {
		try {
			Thread.sleep(2000);
			return eleUtil.getElement(this.updateCustomerSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}
	@Step("...click on support...")
	public void clickOnSupport() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doClick(support);
	}
	@Step("...enter full name...")
	public void enterFullName(String fullName) throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doSendKeys(fullNameValue, fullName);
	}
	@Step("...enter company name...")
	public void enterCompanyName(String compName) {
		eleUtil.doSendKeys(supportCompay, compName);
	}
	@Step("...enter email...")
	public void enterSupportEmail(String emailAdd) {
		eleUtil.doSendKeys(supportEmail, emailAdd);
	}
	@Step("...select help topic...")
	public void selectHelpTopic() {
		eleUtil.doClick(helpTopic);
		List<WebElement> elements=eleUtil.getElements(helpTopicList);
		int size=elements.size();
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']//li)["+randomNumberlatest+"]"));
	}

	@Step("...enter subject...")
	public void enterSupportSubject(String supportSubject) {
		eleUtil.doSendKeys(subject, supportSubject);
	}
	@Step("...select priority ...")
	public void selectPriority() {
		eleUtil.scrollToViewElement(prioritySupport);
		eleUtil.doClick(prioritySupport);
		List<WebElement> elements=eleUtil.getElements(priorityList);
		int size=elements.size();
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']//li)["+randomNumberlatest+"]"));
	}
	@Step("...click on submit...")
	public void clickOnSubmitButton() {
		eleUtil.scrollToViewElement(submitSupport);
		eleUtil.doClick(submitSupport);
	}
	@Step("... checking success message displayed creating a new customer....")
	public boolean isSuccessMessageAfterRaiseTicket() throws InterruptedException {
		try {
			Thread.sleep(2000);
			return eleUtil.getElement(this.supportSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}

	// navagite to quotes page
	@Step("...clicking on regularization Tab in the attendance  page ...")
	public AdminCRMAccountingQuotesPage clickOnQuotesTab() {
		eleUtil.waitForElementPresence(this.quotesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminCRMAccountingQuotesPage(driver);
	}
	// navagite to invoice page
	@Step("...clicking on regularization Tab in the attendance  page ...")
	public AdminCRMAccountingInvoicePage clickOnInvoiceTab() {
		eleUtil.waitForElementPresence(this.invoicesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminCRMAccountingInvoicePage(driver);
	}
	// navagite to expenses page
	@Step("...clicking on regularization Tab in the attendance  page ...")
	public AdminCRMAccountingExpensesPage clickOnExpensesTab() {
		eleUtil.waitForElementPresence(this.expensesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminCRMAccountingExpensesPage(driver);
	}
	// navagite to recurring invoice page
	@Step("...clicking on regularization Tab in the attendance  page ...")
	public AdminCRMAccountingRecurringInvoicePage clickOnRecurringInvoiceTab() {
		eleUtil.waitForElementPresence(this.recurringInvoiceTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminCRMAccountingRecurringInvoicePage(driver);
	}


}
