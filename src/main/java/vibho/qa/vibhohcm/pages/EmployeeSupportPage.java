package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeSupportPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By raiseATicket=By.xpath("//button[text()='Raise a Ticket']");
	private By ticketForMySelf=By.xpath("//span/input[@value='myself']"); 
	private By ticketForOthers=By.xpath("//span/input[@value='others']"); 
	
	private By employeeFullName=By.xpath("//input[@placeholder='Enter fullname']");  
	private By email=By.xpath("//input[@placeholder='Enter your email']"); 
	private By company=By.xpath("//input[@id='input-with-sx' and @ placeholder='Enter company']");
	private By phoneNumber=By.xpath("//input[@id='input-with-sx' and @ placeholder='Enter your phone number']");
	private By helpTopic=By.xpath("(//div[@class='MuiFormControl-root MuiFormControl-fullWidth css-tzsjye'])[1]");
	private By subject=By.xpath("//input[@id='input-with-sx' and @ placeholder='Enter summary of issue']");
	private By description=By.xpath("//div/textarea[@id='input-with-sx' and @ placeholder='Enter description of issue']");
	private By priority=By.xpath("(//div[@class='MuiFormControl-root MuiFormControl-fullWidth css-tzsjye'])[2]");
	
	private By ticketStatus=By.xpath("(//button[@type='button'])[12]");
	private By submitButton=By.xpath("(//button[@type='submit'])[2]"); 
	
	
	//2. Create a page constructor
	public EmployeeSupportPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	@Step("...clicking raise a ticket button in the support...")
	public void clickRaiseATicketButton() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, raiseATicket);
		eleUtil.doActionsClick(raiseATicket);
	}
	@Step("...clicking ticket for myself button in the support...")
	public void clickTicketForMyselfButton() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, ticketForMySelf);
		eleUtil.doActionsClick(ticketForMySelf);
	}
	@Step("...clicking ticket for others button in the support...")
	public void clickTicketForOthersButton() {
		//eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, ticketForOthers);
		eleUtil.doclickUsingJavaScript(ticketForOthers);
	}
	@Step("...entering employee full Name...")
	public void enterEmployeeFullName(String fullName) {
		
		eleUtil.waitForElementVisible(employeeFullName, AppConstants.DEFAULT_LONG_TIME_OUT ).clear();
		eleUtil.doSendKeys(employeeFullName, fullName);
	}
	@Step("...entering company name...")
	public void enterCompanyName(String companyName) {
		eleUtil.waitForElementVisible(this.company, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.company, companyName);
	}
	@Step("...entering employee Email Id...")
	public void enterEmployeeCompanyEmailId(String emailId) { 
		eleUtil.getElement(this.email).clear();
		//eleUtil.waitForElementVisible(email, AppConstants.DEFAULT_SHORT_TIME_OUT ).clear();;
		eleUtil.doSendKeys(email, emailId);
	}
	@Step("...entering employee phone Number...")
	public void enterEmployeePhoneNumber(String mobileNumber) {
		eleUtil.waitForElementVisible(phoneNumber, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(phoneNumber, mobileNumber);
	}
	@Step("...selecting help topic...")
	public void selectHelpTopic(String help) {
		eleUtil.doSelectDropDownByVisibleText(this.helpTopic, help);
	}
	
	@Step("...selecting help topic by index randomly...")
	public String selectHelpTopicRandomlyByIndexAndGetText() {
		//eleUtil.doClick(this.helpTopic);
		return eleUtil.selectDropDownIndexByRandomlyIncludingZeroIndex(this.helpTopic);
	}
	
	@Step("...selecting Help Topic by clicks randomly...")
	public void selectHelpTopicByClicks() {
		eleUtil.doClick(this.helpTopic);
		Random random = new Random();
        int randomNumber = random.nextInt(3) + 1;
		eleUtil.doClick(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li["+randomNumber+"]"));
	}
	
	@Step("...entering subject name...")
	public void enterSubjectName(String subjectName) {
		eleUtil.scrollToViewElement(this.subject);
		eleUtil.waitForElementVisible(this.subject, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.subject, subjectName);
	}
	
	@Step("...entering description...")
	public void enterDescription(String description) {
		eleUtil.scrollToViewElement(this.description);
		eleUtil.waitForElementVisible(this.description, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSendKeys(this.description, description);
	}
	@Step("...selecting priority...")
	public void selectPriority(String priority) {
		eleUtil.scrollToViewElement(this.priority);
		eleUtil.doSelectDropDownByVisibleText(this.priority, priority);
	}
	
	@Step("...selecting priority by index randomly...")
	public String selectPriorityRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyIncludingZeroIndex(this.priority);
	}
	
	@Step("...selecting priority by clicks randomly...")
	public String selectPriorityByClicks() {
		eleUtil.doClick(this.priority);
		Random random = new Random();
        int randomNumber = random.nextInt(3) + 1;
        String priority=eleUtil.doElementGetText(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li["+randomNumber+"]"));
		eleUtil.doClick(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li["+randomNumber+"]"));
		return priority;
	}
	
	
	
	@Step("...clicking ticket status button in the support...")
	public void clickTicketStatusButton() {
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, ticketStatus);
		eleUtil.doActionsClick(ticketStatus);
	}
	@Step("...clicking submit button in the support...")
	public void clickSubmitButton() {
		eleUtil.scrollToViewElement(this.submitButton);
		eleUtil.waitForElementToBeClickable(AppConstants.DEFAULT_LONG_TIME_OUT, submitButton);
		eleUtil.doActionsClick(submitButton);
	}
	
	@Step("...checking Ticket Found or not")
	public boolean checkingTicketFoundStatusAsOpen(String description) {
		By status=By.xpath("//span[text()='"+description+"']/parent::td/following-sibling::td/span[text()='open']");
		try {
		return eleUtil.waitForElementPresence(status, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
		}
		catch(NoSuchElementException e) {
			return false;
		}
		
	}
}
