package vibho.qa.vibhohcm.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminCRMLeadPage {
	
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	
	//1. Private By Locators
	private By accounting=By.xpath("//button[text()='Accounting']");
	
	private By newLeadButton=By.xpath("//button[text()='New lead']");
	private By name=By.name("clientname");//xpath("//div[@class='MuiDialog-container MuiDialog-scrollPaper css-ekeie0']/descendant::input[@name='clientname']");//name("clientname");
	private By email=By.name("email");
	private By buttonCreateLead=By.xpath("//button[text()='Create Lead']");
	private By leadCreatdSucessMsg=By.xpath("//div[contains(text(),'Lead create success')]");
	private By buttonBasic=By.xpath("//div[@class='edit-btn']/button");
	private By searchButton=By.className("search-btn");
	private By editButton=By.xpath("//li[text()='Edit']");
	private By inputSearch=By.className("input-search");
	private By companyName=By.name("company");
	private By leadUpdateSucessMsg=By.xpath("//div[contains(text(),'Lead updated successfully')]");
	private By saveChangedButton=By.xpath("//button[text()='Save changes']");
	private By clientTitle=By.className("kanban-client-title");
	private By addNoteButton=By.xpath("//button[text()='Add Note']");
	private By stages=By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li");
	private By stageClick=By.xpath("//div[@aria-haspopup='listbox']");
	private By TextClick=By.xpath("//div[@aria-label='rdw-editor']");
	private By submitButton=By.xpath("//button[text()='Submit']");
	private By addNoteSucessMsg=By.xpath("//div[contains(text(),'Note added successfully')]");
	private By baseRoot=By.className("kanban-client-list");
	private By addActivity=By.xpath("//button[text()='Add Activity']");
	private By addTitle=By.id("outlined-multiline-flexible");
	private By selectDate=By.xpath("//button[@aria-label='Choose date']");
	private By saveChangesButton=By.xpath("//button[text()='Save changes']");
	private By addActivitySucessMsg=By.xpath("//div[contains(text(),'successfully')]");
	
	//2. Create a page constructor
		public AdminCRMLeadPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
		}

		//3. Create a page actions
		@Step("..... Click on create new lead Button......")
		public void clickOnCreateNewLead() throws InterruptedException {
			Thread.sleep(5000);
			driver.manage().timeouts().implicitlyWait(8,TimeUnit.SECONDS);
			eleUtil.waitForElementPresence(this.newLeadButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(newLeadButton);
		}
		@Step("...enter name of lead...")
		public void enterInputName(String leadName){
			eleUtil.waitForElementPresence(this.name, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doSendKeys(name, leadName);
		}
		@Step("...enter email of lead...")
		public void enterInputEmail(String leadEmail){
			eleUtil.waitForElementPresence(this.email, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doSendKeys(email, leadEmail);
		}
		@Step("..... Click on create lead Button......")
		public void clickOnCreateLead() {
			eleUtil.waitForElementPresence(this.buttonCreateLead, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(buttonCreateLead);
			}
		@Step("... checking success message displayed creating a new lead..")
		public boolean isSuccessMessageDisplayedAfterCreateLead() {
			try {
			return eleUtil.getElement(this.leadCreatdSucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after created  the new lead");
				return false;
			}
			
		}
		@Step("..... click on search Button......")
		public void clickOnSearchButton(String leadName) throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.waitForElementPresence(this.searchButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(searchButton);
			eleUtil.doSendKeys(inputSearch, leadName);
			//eleUtil.doActionsSendKeys(inputSearch, leadName);
			}
		@Step("..... Click on extandable basic button new lead Button......")
		public void clickOnBasicButton() {
			eleUtil.waitForElementPresence(this.buttonBasic, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(buttonBasic);
		}
		@Step("..... Click on edit  button new lead Button......")
		public void clickOnEditButton() {
			eleUtil.waitForElementPresence(this.editButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(editButton);
		}
		@Step("...enter company name of lead...")
		public void enterInputCompanyName(String cName){
			eleUtil.waitForElementPresence(this.companyName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doSendKeys(companyName, cName);
		}
		@Step("..... Click on save changed  button ......")
		public void clickOnSaveChanges() {
			eleUtil.waitForElementPresence(this.saveChangedButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(saveChangedButton);
		}
		@Step("... checking success message displayed creating a new lead..")
		public boolean isSuccessMessageDisplayedAfterUpdateLead() {
			try {
			return eleUtil.getElement(this.leadUpdateSucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after created  the new lead");
				return false;
			}
			
		}
		@Step("..... Click on client title  ......")
		public void clickOnClientTitle() {
			eleUtil.waitForElementPresence(this.clientTitle, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(clientTitle);
		}
		@Step("..... Click on add note  ......")
		public void clickOnAddNote() {
			eleUtil.waitForElementPresence(this.addNoteButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(addNoteButton);
		}
		@Step("..... Click on add note text title  ......")
		public void clickOnAddActivityTitle() {
			eleUtil.waitForElementPresence(this.addTitle, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(addTitle);
			eleUtil.doSendKeys(addTitle, "It's a Activity Title....");
		}
		@Step("..... select the Date  ......")
		public void selectDate(String dateNum) {
			eleUtil.waitForElementPresence(this.selectDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
//			int size=24;
//			Random random = new Random();
//			int randomNumber = random.nextInt(size) + 1;
//			String randomNumberlatest= Integer.toString(randomNumber);
//			System.out.println("date is :"+randomNumberlatest);
			driver.findElement(By.xpath("//button[text()='"+dateNum+"']")).click();
			
		}
		@Step("..... Click on save changes button  ......")
		public void clickOnSaveChangesActivity() {
			//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(saveChangedButton);
		}
		
		@Step("... checking success message displayed after adding a note.....")
		public boolean isSuccessMessageDisplayedAfterAddNote() {
			try {
			return eleUtil.getElement(this.addNoteSucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after added  the text");
				return false;
			}
			
		}
		@Step("... checking success message displayed after adding a note.....")
		public boolean isSuccessMessageDisplayedAfterAddActivity() throws InterruptedException {
			Thread.sleep(2000);
			try {
			return eleUtil.getElement(this.addActivitySucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after added activity ");
				return false;
			}
			
		}
		@Step("..... Click on add activity  ......")
		public void clickOnAddActivity() {
			eleUtil.waitForElementPresence(this.addActivity, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(addActivity);
		}
		@Step("..... Click on add note text title  ......")
		public void clickOnAddNoteText() {
			eleUtil.waitForElementPresence(this.TextClick, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(TextClick);
			eleUtil.doSendKeys(TextClick, "It's an importent Note'");
		}
		@Step("..... Click on add note text title  ......")
		public void clickOnAddActivityText() {
			eleUtil.waitForElementPresence(this.TextClick, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(TextClick);
			eleUtil.doSendKeys(TextClick, "It's an importent activity'");
		}
		@Step("..... Click on submit button  ......")
		public void clickOnSubmit() {
			//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(submitButton);
		}
		@Step("..... Click on submit button  ......")
		public void clickOnBase() {
			//eleUtil.waitForElementPresence(this.submitButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(baseRoot);
		}
		
		
		@Step("..get the list item number....")
		public void listOfStages() {
//			eleUtil.waitForElementPresence(this.stageClick, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.scrollToViewElement(this.stageClick);
			eleUtil.doClick(stageClick);
			List<WebElement> elements=eleUtil.getElements(stages);
			int size=elements.size();
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			String randomNumberlatest= Integer.toString(randomNumber);
			eleUtil.doClick(By.xpath("(//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li)["+randomNumberlatest+"]"));
		}

		// navagite to accouting page
		@Step("...clicking on accouting Tab in the CRM leads  page ...")
		public AdminCRMAccountingCustomersPage clickOnAccountingTab() {
			eleUtil.waitForElementPresence(this.accounting, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
			return new AdminCRMAccountingCustomersPage(driver);
		}

}
