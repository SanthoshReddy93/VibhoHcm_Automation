package vibho.qa.vibhohcm.pages;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminEarningsAndDeductionsPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	private By addEarningsAndDeductions=By.xpath("//span[text()='Add Earning or Deductions']");
	private By nameEarningsAndDeductions=By.xpath("//input[@id='earnings_and_deduction_name']");
	private By typeEarningAndDeductions=By.xpath("//span[@id='select2-earnings_and_deductions_type-container']");
	private By fixedOrVaribaleType=By.id("select2-type-container");
	private By fixedAmountOrPercentage=By.id("select2-configure_amount_based_on-container");
	private By fixedAmountToSend=By.id("percentage_of_CTC");
	private By saveButton=By.xpath("//button[contains(text(),'Save')]");
	private By successMsg=By.xpath("//h2[contains(text(),'Earnings and Deductions Added Successfully')]");
	private By okButton=By.xpath("//button[text()='OK']");
	//private By nameED=By.xpath("//label[contains(text(),'Earnings or Deductions Name')]");

	//2. Create a page constructor
	public AdminEarningsAndDeductionsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	
	@Step("...click on add earingins and deductions...")
	public void clickOnAddEarningsAndDeductions() {
		eleUtil.doClick(addEarningsAndDeductions);
	}
	@Step("...click on earnings and deductions name..")
	public void enterEarningsAndDeductionsName(String name) {
		eleUtil.waitForElementVisible(nameEarningsAndDeductions, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doSendKeys(nameEarningsAndDeductions, name);
	}
	@Step("...select on earnings and deductions type..")
	public void enterEarningsAndDeductionsType() {
		eleUtil.waitForElementVisible(typeEarningAndDeductions, AppConstants.DEFAULT_LONG_TIME_OUT ).click();;
		int size=2;
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		String randomNumberlatest= Integer.toString(randomNumber);
		System.out.println("size:"+randomNumberlatest);
		eleUtil.doClick(By.xpath("(//ul[@class='select2-results__options']//li)["+randomNumberlatest+"]"));
		}
	@Step("...select on Fixed type..")
	public void enterEarningsAndDeductionsFixedType() {
		eleUtil.waitForElementVisible(fixedOrVaribaleType, AppConstants.DEFAULT_LONG_TIME_OUT ).click();;
		eleUtil.doClick(By.xpath("(//ul[@class='select2-results__options']//li)["+1+"]"));
	}
	@Step("...select on Fixed percentage..")
	public void selectFixedpecentage() {
		eleUtil.waitForElementVisible(fixedAmountOrPercentage, AppConstants.DEFAULT_LONG_TIME_OUT ).click();;
		eleUtil.doClick(By.xpath("(//ul[@class='select2-results__options']//li)["+2+"]"));
	}
	@Step("...send fixed amount fixed or deductions name..")
	public void fixedAmount(String amount) {
		eleUtil.waitForElementVisible(fixedAmountToSend, AppConstants.DEFAULT_LONG_TIME_OUT );
		eleUtil.doSendKeys(fixedAmountToSend, amount);
	}
	@Step("..click on save button...")
	public void clickOnSaveButton() {
		eleUtil.doClick(saveButton);
	}
	@Step("... checking success message after creating pay run....")
	public boolean sucessDisplayedMessageAfterAddingEarningsAndDeductions() throws InterruptedException{
		try {
			Thread.sleep(2000);
			return eleUtil.getElement(this.successMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}
	@Step("..click on ok button...")
	public void clickOnOkButton() {
		eleUtil.doClick(okButton);
	}
	
}
