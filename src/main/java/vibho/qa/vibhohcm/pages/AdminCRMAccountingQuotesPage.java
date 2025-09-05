package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminCRMAccountingQuotesPage {

	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private AdminAttendancePage adminAttandancePage;

	private By newQuotesButton=By.xpath("//button[contains(text(),'New')]");
	private By selectCustomer=By.xpath("//div[text()='Select or add a customer']");
	private By customerList=By.xpath("//div[@class='poetise-row']");
	private By dateQuote=By.xpath("//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-edgeEnd MuiIconButton-sizeMedium css-slyssw']");
	private By itemButton=By.xpath("//textarea[@placeholder='Type or click to select an item.']");
	private By itemDetailsList=By.xpath("//div[@class='foreguts-pen']//div");
	private By saveAndSendButton=By.xpath("//button[text()='Save and Send']");
	private By quoteAmount=By.xpath("//div[text()='QUOTE AMOUNT']");
	private By discountValue=By.xpath("//input[@value='0']");
	private By edit =By.xpath("//div[text()='Edit']");
	private By converToInvoice=By.xpath("//div[text()='Convert to Invoice']");
	private By quotesTab=By.xpath("//li[text()='Quotes']");
	private By saveAndSendButtonInVocie=By.xpath("//button[text()='Save and Send']");
	private By sign=By.className("curvedly-brie");
	private By proceedButton=By.xpath("//button[text()='Proceed']");
	private By invoiceAmount=By.xpath("//div[text()='INVOICE AMOUNT']");
	


	//2. Create a page constructor
	public AdminCRMAccountingQuotesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("..... Click on new quotes button  ......")
	public void clickOnNewQuotes() throws InterruptedException {
		Thread.sleep(5000);
		eleUtil.waitForElementPresence(this.newQuotesButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(newQuotesButton);
	}
	
	@Step("....select or add a customer ....")
	public void selectCustomerName() throws InterruptedException {
		eleUtil.doClick(selectCustomer);
		Thread.sleep(3000);
		List<WebElement> elements=eleUtil.getElements(customerList);
		int size=elements.size();
		System.out.println("size:"+size);
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		System.out.println("randomNumber:"+randomNumber);
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//div[@class='poetise-row'])["+randomNumberlatest+"]"));
	}
	@Step("...select the Date....")
	public void selectDate(String Date) throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.waitForElementVisible(this.dateQuote, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		int size=30;
		System.out.println("size:"+size);
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		System.out.println("randomNumber:"+randomNumber);
		String randomNumberlatest= Integer.toString(randomNumber);
		Thread.sleep(3000);
		eleUtil.doClick(By.xpath("//button[text()='"+randomNumberlatest+"']"));
	}
	@Step("....select the item from list....")
	public void selectItem() {
		eleUtil.doClick(itemButton);
		List<WebElement> elements=eleUtil.getElements(itemDetailsList);
		int size=elements.size();
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		System.out.println("randomNumber:"+randomNumber);
		String randomNumberlatest= Integer.toString(randomNumber);
		eleUtil.doClick(By.xpath("(//div[@class='foreguts-pen']//div)["+randomNumberlatest+"]"));
	}
	@Step("...enter discount....")
	public void enterDiscount() {
		eleUtil.scrollToViewElement(discountValue);
		eleUtil.doClick(discountValue);
		int size=30;
		Random random = new Random();
		int randomNumber = random.nextInt(size) + 1;
		System.out.println("randomNumber:"+randomNumber);
		String randomNumberlatest= Integer.toString(randomNumber);
		System.out.println("randomNumberlatest"+randomNumberlatest);
		eleUtil.doSendKeys(discountValue, randomNumberlatest);
		
	}
	@Step("...click on save and send button...")
	public void clickOnSaveAndSendButton() {
		eleUtil.doClick(saveAndSendButton);
	}
	@Step("... is quote amount displayed after create a quote....")
	public boolean isMessageDisplayedAfterCreateQuote() throws InterruptedException {
		Thread.sleep(3000);
		try {
		return eleUtil.getElement(this.quoteAmount).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}
		
	}
	@Step("...click on conever to invoice button...")
	public void clickOnconvertToInvoiceButton() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(converToInvoice);
	}
	@Step("..... Click on quotes tab  ......")
	public void clickOnquotes() {
		eleUtil.waitForElementPresence(this.quotesTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(quotesTab);
	}
	
	@Step("...click on save and send button...")
	public void clickOnSaveAndSendInvoceButton() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.scrollToViewElement(saveAndSendButtonInVocie);
		eleUtil.doClick(saveAndSendButtonInVocie);
	}

	@Step("...click on sign button...")
	public void clickOnSignButton() {
		eleUtil.doClick(sign);
	}
	@Step("...click on proceed button...")
	public void clickOnProceedButton() {
		eleUtil.doClick(proceedButton);
	}
	@Step("... is quote amount displayed after create a quote....")
	public boolean isMessageDisplayedAfterCreateInvoice() throws InterruptedException {
		Thread.sleep(3000);
		try {
		return eleUtil.getElement(this.invoiceAmount).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}
		
	}
}
