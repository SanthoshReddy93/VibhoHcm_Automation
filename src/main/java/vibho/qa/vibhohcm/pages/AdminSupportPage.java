package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminSupportPage {

	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators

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
	private By ticketForOthers=By.xpath("//span[text()='Ticket for Others']");
	private By ticketStatus=By.xpath("//button[text()='Ticket Status']");
	private By tableDate=By.xpath("//tbody[@class='MuiTableBody-root css-1q3k3jy']/tr");
	

	//2. Create a page constructor
	public AdminSupportPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	@Step("...enter full name...")
	public void enterFullName(String fullName) throws InterruptedException {
		Thread.sleep(8000);
		eleUtil.doSendKeys(fullNameValue, fullName);
	}
	@Step("...enter company name...")
	public void enterCompanyName(String compName) throws InterruptedException {
		Thread.sleep(3000);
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
			Thread.sleep(3000);
			return eleUtil.getElement(this.supportSucessMsg).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after created  the new customer");
			return false;
		}

	}
	@Step("..click on ticket for others.... ")
	public void clickOnTicketForOthers() {
		eleUtil.doClick(ticketForOthers);
	}
	@Step("..click on ticket status.... ")
	public void clickOnTicketStatus() {
		eleUtil.doClick(ticketStatus);
	}
	@Step("..check the table data.... ")
	public boolean checkTableDatePresentOrNot() throws InterruptedException {
		Thread.sleep(6000);
		List<WebElement> elements=eleUtil.getElements(tableDate);
		int size=elements.size();
		if(size>0) return true;
		else return false;
	}
	
}

