package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminClaimTypesPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line

	//private By locators
	private By addClaimTypeButton=By.xpath("//span[contains(text(),'Add Claim Type')]/parent::a");
	//span[contains(text(),'Add Claim Type')]/parent::a

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name='search']");

	private By claimTypeName=By.id("designation_name");
	private By claimTypeShortCode=By.name("code");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By cancelButton=By.xpath("//a[contains(text(),'Cancel')]");
	private By backButton=By.xpath("//span[contains(text(),'Back')]/parent::a");

	private By successMessageAfterSaving=By.xpath("//h2[text()='Claim Type saved successfully...']");
	private By okButton=By.xpath("//button[contains(text(),'OK')]");

	private By updateButton=By.xpath("//button[contains(text(),'Update')]");
	private By successMessageAfterUpdating=By.xpath("//h2[text()='Claim Type Updated successfully...']");
	private By errorMessageAlreadyClaimTypeExist=By.xpath("//h2[text()='This Claim Type already existed!...']");
	private By errorMessageAlreadyClaimTypeShortCodeExist=By.xpath("//h2[text()='This Claim Short Code already existed!...']");
	//constructor
	public AdminClaimTypesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting claim types page url...")
	public String getAdminClaimTypesURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_CLAIM_TYPES_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Claim Types Page URL: "+url);
		return url;
	}

	@Step("...clicking Add Claim type button...")
	public void clickAddClaimTypeButton() {
		eleUtil.waitForElementPresence(this.addClaimTypeButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(this.addClaimTypeButton);
	}



	@Step("...entering Claim Type name...")
	public void enterClaimTypeName(String claimTypeName) {
		eleUtil.waitForElementPresence(this.claimTypeName, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.claimTypeName, claimTypeName);
	}

	@Step("...entering Claim Type Short code...")
	public void enterClaimTypeShortCode(String claimTypeShortCode) {
		eleUtil.waitForElementPresence(this.claimTypeShortCode, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.claimTypeShortCode, claimTypeShortCode);
	}

	@Step("...clicking Save Button in Claim Type...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doActionsClick(this.saveButton);
	}

	@Step("...clicking Back Button in Claim Type...")
	public void clickBackButton() {
		eleUtil.waitForElementVisible(this.backButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.backButton);
	}

	@Step("... getting success message after saving the Claim Type")
	public String getSuccessMessageAfterSaving() {
		eleUtil.waitForElementPresence(this.successMessageAfterSaving, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterSaving);
	}

	@Step("... checking success message displayed after saving the Claim Type")
	public boolean isSuccessMessageDisplayedAfterSaving() {
		try {
			return eleUtil.getElement(this.successMessageAfterSaving).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed in claim type after saving");
			return false;
		}
	}

	@Step("...clicking Ok Button in after saving Claim Type...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}

	@Step("... getting error message already exist claim type ")
	public String getErrorMessageAlreadyClaimTypeExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyClaimTypeExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyClaimTypeExist);
	}
	
	@Step("... checking error message already exist claim type displayed")
	public boolean isErrorMessageAlreadyClaimTypeExistDisplayed() {
		try {
			return eleUtil.getElement(this.errorMessageAlreadyClaimTypeExist).isDisplayed();
		}
		catch (NoSuchElementException e) {
			System.out.println("error message already exist claim type not displayed");
			return false;
		}
	}


	@Step("... getting error message already exist claim type short code")
	public String getErrorMessageAlreadyClaimTypeShortCodeExist() {
		eleUtil.waitForElementPresence(this.errorMessageAlreadyClaimTypeShortCodeExist, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.errorMessageAlreadyClaimTypeShortCodeExist);
	}

	@Step("... checking error message already exist claim type  short code displayed")
	public boolean isErrorMessageAlreadyClaimTypeShortCodeDExistDisplayed() {
		try {
			return eleUtil.getElement(this.errorMessageAlreadyClaimTypeShortCodeExist).isDisplayed();
		}
		catch (NoSuchElementException e) {
			System.out.println("error message already exist claim type  short code not displayed");
			return false;
		}
	}

	@Step("...clicking expandable search icon button...")
	public void clickExpandableSearchButton() {
		eleUtil.waitForElementPresence(expandableSearchIcon, AppConstants.DEFAULT_LONG_TIME_OUT).click();
	}
	@Step("...entering search key in search bar...")
	public void enterSearchKeyInSearchBar(String searchKey) {
		eleUtil.waitForElementPresence(this.searchBar, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.searchBar, searchKey);
	}

	@Step("... getting text of the searched claim Type")
	public String getTextOfTheSeachedClaimType(String claimType) {
		eleUtil.waitForElementPresence(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+claimType+"']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(By.xpath("//thead/following-sibling::tbody/tr/td[2][text()='"+claimType+"']"));
	}

	@Step("...clicking edit Button of the searched claim Type...")
	public void clickEditButton(String claimType) {
		eleUtil.waitForElementVisible(By.xpath("//td[contains(text(),'"+claimType+"')]/following-sibling::td[3]/descendant::button"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(By.xpath("//td[contains(text(),'"+claimType+"')]/following-sibling::td[3]/descendant::button"));
	}

	@Step("...clicking Update Button in claim Type...")
	public void clickUpdateButton() {
		eleUtil.waitForElementVisible(this.updateButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.updateButton);
	}


	@Step("... getting success message after updating the claim Type")
	public String getSuccessMessageAfterUpdating() {
		eleUtil.waitForElementPresence(this.successMessageAfterUpdating, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessageAfterUpdating);
	}


	@Step("... checking success message displayed after Updating the Claim Type")
	public boolean isSuccessMessageDisplayedAfterUpdating() {
		try {
			return eleUtil.getElement(this.successMessageAfterUpdating).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("success message is not displayed in claim type after updating");
			return false;
		}
	}

}
