package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminCRMAccountingExpensesPage {
	
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//private AdminAttendancePage adminAttandancePage;
	
	private By newExpensesButton=By.xpath("//button[contains(text(),'New')]");
	private By dateExpences=By.xpath("//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-edgeEnd MuiIconButton-sizeMedium css-slyssw']");
	private By selectExpencesAccount=By.xpath("//div[text()='Select an account']");
	private By accountList=By.xpath("//div[@class='pullmans-tom']//div");
	private By amount = By.id("outlined-basic");
	private By paidThrough=By.xpath("//div[text()='Employee Advance']");
	private By vendor= By.xpath("//div[text()='Select vendor']");
	private By vendorName=By.xpath("//div[@class='pullmans-tom']/div");
	private By saveExpences=By.xpath("//button[text()='Save expense']");
	private By expencesSucessMsg=By.xpath("//div[contains(text(),'success')]");
	
	//2. Create a page constructor
		public AdminCRMAccountingExpensesPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
		}
		
		@Step("..... Click on new expences button  ......")
		public void clickOnNewExpences() throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.waitForElementPresence(this.newExpensesButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(newExpensesButton);
		}

		@Step("...select the Date....")
		public void selectDate() throws InterruptedException {
			Thread.sleep(3000);
			eleUtil.waitForElementVisible(this.dateExpences, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
			int size=30;
			System.out.println("size:"+size);
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			System.out.println("randomNumber:"+randomNumber);
			String randomNumberlatest= Integer.toString(randomNumber);
			Thread.sleep(3000);
			eleUtil.doClick(By.xpath("//button[text()='"+randomNumberlatest+"']"));
		}
		
		@Step("..... Click on new expences button  ......")
		public void 	selectExpencessAccount() {
			eleUtil.waitForElementPresence(this.selectExpencesAccount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(selectExpencesAccount);
			List<WebElement> elements=eleUtil.getElements(accountList);
			int size=elements.size();
			System.out.println("size:"+size);
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			System.out.println("randomNumber:"+randomNumber);
			String randomNumberlatest= Integer.toString(randomNumber);
			eleUtil.doClick(By.xpath("(//div[@class='pullmans-tom']//div)["+randomNumberlatest+"]"));
			
		}
		@Step("....send expence Aount....")
		public void sendExpencesAmount(String amnt) {
			eleUtil.doSendKeys(amount, amnt);
			
		}
		
		@Step("..... Click on paid through  ......")
		public void 	selectPaidThrough() {
			eleUtil.waitForElementPresence(this.selectExpencesAccount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(selectExpencesAccount);
			List<WebElement> elements=eleUtil.getElements(accountList);
			int size=elements.size();
			System.out.println("size:"+size);
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			System.out.println("randomNumber:"+randomNumber);
			String randomNumberlatest= Integer.toString(randomNumber);
			eleUtil.doClick(By.xpath("(//div[@class='pullmans-tom']//div)["+randomNumberlatest+"]"));
			
		}
		@Step("...select the vendor...")
		public void selectVendor() {
			eleUtil.doClick(vendor);
			eleUtil.doClick(vendorName);
		}
		@Step("...do click on save expences...")
		public void doClickOnSaveExpences() {
			eleUtil.doClick(saveExpences);
			
		}
		
		@Step("... is quote amount displayed after create a quote....")
		public boolean isMessageDisplayedAfterCreateExpences() throws InterruptedException {
			Thread.sleep(3000);
			try {
			return eleUtil.getElement(this.expencesSucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after created  the new customer");
				return false;
			}
			
		}
}
