package vibho.qa.vibhohcm.pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminReasnosPage {
	
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line

	//1. Private By Locators
	//private By logoutLink = By.partialLinkText("Logout");
	private By addReasonsButton=By.xpath("//span[text()='Add Reason']");
	private By reasonsName=By.id("resignation_type_name");
	private By saveButton=By.xpath(" //button[contains(text(),'Save')]");
	private By searchButton=By.className("expandable-search-label");
	private By reasonMsg=By.id("swal2-title");
	private By okButton=By.xpath("//button[text()='OK']");
	
	
	//2. Create a page constructor
		public AdminReasnosPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
		}
		
		//3. Create a page actions
		@Step("..... click on add reasons button......")
		public void clickOnAddReasons() {
			//eleUtil.waitForElementPresence(this.addReasonsButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
			eleUtil.doActionsClick(addReasonsButton);
		}
		
		@Step("...enter a reason ....")
		public void enterReason(String reasonName) {
			eleUtil.doSendKeys(reasonsName, reasonName);
		}
		
		@Step("..click on save Button...")
		public void clickOnSave() {
			eleUtil.doClick(saveButton);
		}
		@Step("...click on ok button after status changed")
		public boolean clickOnOKButton() {
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			eleUtil.waitForElementPresence(this.reasonMsg, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doElementIsDisplayed(reasonMsg);
			try {
				eleUtil.doClick(okButton);
				return true;
			}catch(NoSuchElementException e) {
				System.out.println(" ok button is not available");
				return false;
			}
		
		}
}
