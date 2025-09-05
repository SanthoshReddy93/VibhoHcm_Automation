package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminPublicHolidaysPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By addButton=By.xpath("//span[text()='Add Public Holiday']");
	private By holidayName=By.id("name");
	private By dateId=By.id("date");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By okButton=By.xpath("//button[text()='OK']");
	private By holidaySuccessMessage=By.xpath("//h2[contains(text(),'Holiday added successfully...')]");
	private By searchButton=By.className("expandable-search-label");//By.xpath("//button[text()='Submit']");
	private By searchId=By.id("search");
	private By dropDownButton=By.id("dropdownMenuButton");
	private By editButton=By.xpath("//a[text()='Edit']");
	private By updateButton=By.xpath("//button[text()='Update']");
	private By activeButton=By.xpath("//button[text()='Active']");
	private By msgId=By.id("swal2-content");
	private By yesButton=By.xpath("//button[text()='Yes']");
	private By updateStatusSucessMsg=By.xpath("//h2[contains(text(),'Holiday status updated successfully...')]");
	private By updateHolidaySucessMsg=By.xpath("//h2[contains(text(),'Holiday updated successfully...')]");
	
	//2. Create a page constructor
	public AdminPublicHolidaysPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	@Step("...getting admin Public holidays page url...")
	public String getAdminPublicHolidaysPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_PUBLIC_HOLIDAYS_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Public Holidays Page URL: "+url);
		return url; 
	}
	
	@Step("...click on add a public holiday button...")
	public void ClickOnAddPublicHoliday() {
		eleUtil.waitForElementPresence(this.addButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(addButton);
	}
	@Step("...enter a public holiday name...")
	public void enterPublicHolidayname(String name) {
		eleUtil.waitForElementPresence(this.holidayName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(holidayName, name);
	}
	
	@Step("....select the Date for holiday...")
	public void selectHolidayDate(String holidayDate) {
		eleUtil.waitForElementPresence(this.dateId, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.selectCalenderDate(holidayDate);
		
	}
	@Step("...clicking Save Button in leaves...")
	public void clickSaveButton() throws InterruptedException {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
		Thread.sleep(8000);
	}
	@Step("...clicking OK Button in public holiday...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(okButton);
	}
	
	@Step("... checking success message displayed after saving the add public holiday...")
	public boolean isSuccessMessageDisplayedAddingHoliday() {
		try {
		return eleUtil.getElement(this.holidaySuccessMessage).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the add leaves");
			return false;
		}
		
	}
	@Step("....click on search and enter input field...")
	public void clickOnSearch(String newName) throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.waitForElementVisible(searchButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doSendKeys(searchId, newName);
		
	}
	@Step("...clicking on dropdown button...")
	public void clickOnDropDown() {
		eleUtil.waitForElementVisible(dropDownButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(dropDownButton);
	}
	@Step("...clicking on edit Button ...")
	public void clickOnEdit() {
		eleUtil.waitForElementVisible(editButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(editButton);
	}
	@Step("...clicking update Button in public holidays...")
	public void clickOnUpdate() throws InterruptedException {
		eleUtil.waitForElementVisible(updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(updateButton);
		Thread.sleep(5000);
	}
	@Step("...check exit interview staus msg and click yes...")
	public void clickOnYesForStatusChanged() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.doElementIsDisplayed(msgId);
		eleUtil.doClick(yesButton);
		Thread.sleep(5000);
	}
	@Step("...clicking update Button in public holidays...")
	public void clickOnActive() {
		//eleUtil.waitForElementVisible(activeButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(activeButton);
	}
	@Step("... checking success message for active change  after update  the  public holiday...")
	public boolean isSuccessMessageDisplayedUpdateHoliday() {
		try {
		return eleUtil.getElement(this.updateHolidaySucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the add leaves");
			return false;
		}
		
	}
	
	@Step("... checking success message for active change  after update  the  public holiday...")
	public boolean isSuccessMessageDisplayedStatusUpdateHoliday() {
		try {
		return eleUtil.getElement(this.updateStatusSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the add leaves");
			return false;
		}
		
	}

}
