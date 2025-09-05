package vibho.qa.vibhohcm.pages;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeClaimsPage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	private By addClaim=By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By claimType=By.id("claim_type_id");
	private By claimDate=By.name("date");
	private By claimAmount=By.id("amount");
	private By comments=By.id("comments");
	private By uploadDocuments=By.id("simage");
	private By saveButton=By.xpath("//button[text()='Save']");
	private By successMessage=By.xpath("//h2[text()='The claim has been successfully submitted...']");
	private By okButton=By.xpath("//button[text()='OK']");

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By cancelClaim=By.xpath("(//a[@class='btn btn-danger waves-effect waves-light'])[1]");

	private By alertMessage=By.id("swal2-content");
	private By yesButton=By.xpath("//button[text()='Yes']");
	
	private By cancelSuccessMessage=By.xpath("//h2[text()='Claim Cancelled Successfully...']");
	private By okCancelButton=By.xpath("//button[text()='OK']");
	
	//2. Create a page constructor
	public EmployeeClaimsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create a page actions

	@Step("... click on addclaims button....")
	public void clickOnAddClaimsButton() {
		eleUtil.doClick(addClaim);
	}
	@Step("...selecting claim type by name...")
	public void selectClaimType(String employeeClaimType) {
		eleUtil.doSelectDropDownByVisibleText(this.claimType, employeeClaimType);
	}

	@Step("...selecting claim type by index randomly...")
	public String selectClaimTypeRandomlyByIndexAndGetText() {
		return eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.claimType);
	} 
	@Step("...selecting component Purchase Date ...")
	public void selectClaimDate(String claimDate) {
		eleUtil.waitForElementVisible(this.claimDate, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.selectUiDatePickerCalenderDate(this.claimDate,claimDate);
	}

	@Step("...entering claim amount ...")
	public void enterClaimAmount(String employeeClaimAmount) {
		eleUtil.waitForElementVisible(this.claimAmount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.doSendKeys(claimAmount, employeeClaimAmount);;
	}
	@Step("...entering claim comments ...")
	public void enterComments(String claimComments) {
		eleUtil.waitForElementVisible(this.comments,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
		eleUtil.doSendKeys(comments, claimComments);
	}
	@Step("...choosing Supporting documents ...")
	public void choosingSupportingDocument(String uploadDocument ) {
		eleUtil.getElement(this.uploadDocuments).sendKeys(System.getProperty("user.dir")+"./src/test/resources/upload documents/"+uploadDocument);
	}
	@Step("...clicking save Button in claims...")
	public void clickSaveButton() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	@Step("... getting success message after submit the claim")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}

	@Step("... checking success message displayed after submit the claim")
	public boolean isSuccessMessageDisplayedAfterSubmit() {
		try {
			return eleUtil.getElement(this.successMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed after submit the claim");
			return false;
		}
	}
	@Step("...clicking save Button in claims...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	@Step("...clicking expandable search Icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.doSendKeys(searchBar, searchKey);

	}
	@Step("...clicking cancel claim button...")
	public void clickCancelButton() {
		eleUtil.waitForElementVisible(this.cancelClaim, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//eleUtil.scrollToViewElement(this.cancelClaim); 
		eleUtil.doclickUsingJavaScript(this.cancelClaim);
	}
	@Step("... getting alert message after cancel the claim")
	public String getAlertMessageAfterCancel() {
		eleUtil.waitForElementPresence(this.alertMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.alertMessage);
	}

	@Step("... checking alert message displayed after submit the claim")
	public boolean isSuccessAlertDisplayedAfterCancel() {
		try {
			return eleUtil.getElement(this.alertMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("alert message is not displayed after cancel the claim");
			return false;
		}
	}
		@Step("...clicking yes Button in claims...")
		public void clickYesButton() {
			eleUtil.waitForElementVisible(this.yesButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.yesButton);
		}
		@Step("... getting cancel success message after cancel the claim")
		public String getCancelSuccessMessageAfterCancel() {
			eleUtil.waitForElementPresence(this.cancelSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			return eleUtil.doElementGetText(this.cancelSuccessMessage);
		}

		@Step("... checking success message displayed after submit the claim")
		public boolean isCancelSuccessMessageDisplayedAfterCancel() {
			try {
				return eleUtil.getElement(this.cancelSuccessMessage).isDisplayed();
			}
			catch(NoSuchElementException e) {
				System.out.println("success message is not displayed after cancel the claim");
				return false;
			}
		}
		@Step("...clicking ok cancel Button in claims...")
		public void clickOkCancelButton() {
			eleUtil.waitForElementVisible(this.okCancelButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(this.okCancelButton);
		}
	}

