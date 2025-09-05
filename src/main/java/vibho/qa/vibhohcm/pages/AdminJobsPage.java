package vibho.qa.vibhohcm.pages;

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminJobsPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	
	//application form details
	private By addCandidate=By.xpath("//span[text()='Add Candidate']");
	private By firstName=By.id("fname");
	private By lastName=By.id("lname");
	private By email=By.id("email");
	private By phoneNo=By.id("phone_no");
	private By address=By.id("address");
	private By postCode=By.id("postcode");
	private By city=By.id("city");
	private By state=By.id("state");
	private By country=By.id("country");
	private By currentCTC=By.id("ctc_to");
	private By noticePeriod=By.id("notice_period");
	private By next=By.xpath("//input[@value='Next']");
	private By maritalStatusSingle=By.xpath("//label[@class='custom-control-label' and text()='Single']");
	private By maritalStatusMarried=By.xpath("//label[@class='custom-control-label' and text()='Married']");
	private By maritalStatusPreferNotSay=By.xpath("//label[@class='custom-control-label' and text()='Prefer not to say']");
	private By genderMale=By.xpath("//label[@class='custom-control-label' and text()='Male']");
	private By genderFemale=By.xpath("//label[@class='custom-control-label' and text()='Female']");
	private By genderPreferNotSay=By.xpath("(//label[@class='custom-control-label' and text()='Prefer not to say'])[2]");
	
	//work experience
	private By companyName=By.id("company_name_1");
	private By designation=By.id("designation_1");
	
	//education details
	private By typeEducationClick=By.className("selection");
	private By educationTypeList=By.xpath("//ul[@id='select2-type_1-results']/li");
	//private By typeEducation=By.id("select2-type_1-result-nzpe-0");
	private By course=By.xpath("(//span[@class='selection'])[2]");
	private By courseList=By.id("//ul[@id='select2-course_1-results' and @class='select2-results__options']//li");
	private By instituteName=By.id("institution_name_1");
	private By specialisation=By.id("specialisation_1");
	
	//skills detials
	private By skills=By.xpath("//input[@placeholder='Enter Skills']");
	
	//resume
	private By resume=By.id("resume");//xpath("(//input[@type='text'])[15]");//.name("filedrag");
	
	private By submit=By.xpath("//input[@value='Submit']");
	private By sucessMsg=By.xpath("//strong[contains(text(),'Success')]");
	
	private By back=By.xpath("//span[contains(text(),'Back')]");
	private By searchButton = By.className("expandable-search-label");
	private By searchElement=By.id("search");
	private By sourceApplied=By.id("source_applied");
	
	
	//2. Create a page constructor
		public AdminJobsPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver); //for Utils add this line
		}
		
		//application form methods
		
		@Step("..... Click on add candidate button  ......")
		public void clickOnAddCandidate() throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.waitForElementPresence(this.addCandidate, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			eleUtil.doClick(addCandidate);
		}
		@Step("...entering condidate first Name...")
		public void enterCandidateFirstName(String condidateFirstName) {
			eleUtil.waitForElementVisible(firstName, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(firstName, condidateFirstName);
		}
		@Step("...entering condidate last Name...")
		public void enterCandidateLastName(String condidateLastName) {
			eleUtil.waitForElementVisible(lastName, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(lastName, condidateLastName);
		}
		@Step("...entering condidate email...")
		public void enterCandidateEmail(String condidateEmail) {
			eleUtil.waitForElementVisible(email, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(email, condidateEmail);
		}
		@Step("...entering condidate phone number...")
		public void enterCandidatePhoneNumber(String condidatePhoneNumber) {
			eleUtil.waitForElementVisible(phoneNo, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(phoneNo, condidatePhoneNumber);
		}
		@Step("...selecting marital status...")
		public void selectCandidateMaritalStatus(String gender) {
			if(gender.toLowerCase()=="single") {
				eleUtil.doClick(maritalStatusSingle);
			}
			else if(gender.toLowerCase()=="married") {
				eleUtil.doClick(maritalStatusMarried);
			}
			else if(gender.toLowerCase()=="Prefer Not to Say") {
				eleUtil.doClick(maritalStatusPreferNotSay);
			}
		}
		@Step("...selecting candidate gender...")
		public void selectCandidateGender(String gender) {
			if(gender.toLowerCase()=="male") {
				eleUtil.doClick(genderMale);
			}
			else if(gender.toLowerCase()=="female") {
				eleUtil.doClick(genderFemale);
			}
			else if(gender.toLowerCase()=="Prefer Not to Say") {
				eleUtil.doClick(genderPreferNotSay);
			}
		}
		@Step("...entering condidate address...")
		public void enterCandidateAddress(String condidateAddress) {
			eleUtil.waitForElementVisible(address, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(address, condidateAddress);
		}
		@Step("...entering condidate postcode...")
		public void enterCandidatepostCode(String condidatePostCode) {
			eleUtil.waitForElementVisible(postCode, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(postCode, condidatePostCode);
		}
		@Step("...entering condidate city...")
		public void enterCandidateCity(String condidateCity) {
			eleUtil.waitForElementVisible(city, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(city, condidateCity);
		}
		@Step("...entering condidate state...")
		public void enterCandidateState(String condidateState) {
			eleUtil.waitForElementVisible(state, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(state, condidateState);
		}
		@Step("...entering condidate country...")
		public void enterCandidateCountry(String condidateCountry) {
			eleUtil.waitForElementVisible(country, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(country, condidateCountry);
		}
		@Step("...entering condidate current ctc...")
		public void enterCandidateCurrentCTC(String condidateCurrentCTC) {
			eleUtil.waitForElementVisible(currentCTC, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(currentCTC, condidateCurrentCTC);
		}
		@Step("...entering condidate current notice period...")
		public void enterCandidateNoticePeriod(String condidateNoticePeriod) {
			eleUtil.waitForElementVisible(noticePeriod, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(noticePeriod, condidateNoticePeriod);
		}
		@Step("...Click on next button...")
		public void clickOnNextButton() {
			eleUtil.waitForElementVisible(next, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.scrollToViewElement(next);
			eleUtil.doClick(next);
		}
		
		//work experience methods
		
		@Step("...entering condidate comapany name...")
		public void enterCandidateCompanyName(String condidateCompanyName) {
			eleUtil.waitForElementVisible(companyName, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(companyName, condidateCompanyName);
		}
		@Step("...entering condidate current designation...")
		public void enterCandidateDesignation(String condidateDesignation) {
			eleUtil.waitForElementVisible(designation, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(designation, condidateDesignation);
		}
		
		//education details metods
		
		@Step("...select condidate type ...")
		public void selectCandidateType() {
			eleUtil.waitForElementVisible(typeEducationClick, AppConstants.DEFAULT_LONG_TIME_OUT ).click();;
			List<WebElement> elements=eleUtil.getElements(educationTypeList);
			int size=elements.size();
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			if(randomNumber==1) {
				String randomNumberlatest= Integer.toString(randomNumber+1);
				System.out.println("randomNumberlatest:"+randomNumber);
				eleUtil.doClick(By.xpath("(//ul[@id='select2-type_1-results']/li)["+randomNumberlatest+"]"));
			}else {
				System.out.println("randomNumber:"+randomNumber);
				String randomNumberlatest= Integer.toString(randomNumber);
				eleUtil.doClick(By.xpath("(//ul[@id='select2-type_1-results']/li)["+randomNumberlatest+"]"));
			}
			
			//eleUtil.doClick(typeEducation);
		}
		@Step("...select condidate course ...")
		public void selectCandidateCourse() {
			eleUtil.waitForElementVisible(course, AppConstants.DEFAULT_LONG_TIME_OUT ).click();;
			List<WebElement> elements=eleUtil.getElements(courseList);
			int size=7;//elements.size();
			System.out.println("course size="+size);
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			if(randomNumber==1) {
				String randomNumberlatest= Integer.toString(randomNumber+1);
				System.out.println("randomNumberlatest:"+randomNumber);
				eleUtil.doClick(By.xpath("(//ul[@id='select2-course_1-results']/li)["+randomNumberlatest+"]"));
			}else {
				String randomNumberlatest= Integer.toString(randomNumber);
				System.out.println("randomNumberlatest:"+randomNumber);
				eleUtil.doClick(By.xpath("(//ul[@id='select2-course_1-results']/li)["+randomNumberlatest+"]"));
				}
			}
		@Step("...entering condidate insitution name ...")
		public void enterCandidateInsitutionName(String condidateInsitutionName) {
			eleUtil.waitForElementVisible(instituteName, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(instituteName, condidateInsitutionName);
		}
		@Step("...entering condidate insitution name ...")
		public void enterCandidatespecialisation(String condidateSpecialisationName) {
			eleUtil.waitForElementVisible(specialisation, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(specialisation, condidateSpecialisationName);
		}
		
		//skills methods
		@Step("...entering condidate skills ...")
		public void enterCandidateSkills(String condidateSkills) {
			eleUtil.waitForElementVisible(skills, AppConstants.DEFAULT_LONG_TIME_OUT );
			eleUtil.doSendKeys(skills, condidateSkills);
		}
		
		//resume
		
		@Step("..click on choose file...")
		public void clickOnChooseFile(String fileName) throws InterruptedException {
			//Thread.sleep(5000);
			driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
			eleUtil.waitForElementPresence(this.resume, AppConstants.DEFAULT_SHORT_TIME_OUT);
			eleUtil.waitForElementPresence(this.resume, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(System.getProperty("user.dir")+"./src/test/resources/template documents/"+fileName);
		}
		
		@Step("...click on submit")
		public void clickOnSubmit() {
			eleUtil.waitForElementPresence(this.submit, AppConstants.DEFAULT_SHORT_TIME_OUT);
			eleUtil.doClick(submit);
		}
		
		@Step("... checking success message displayed creating a new cadidate....")
		public boolean isSuccessMessageDisplayedAfterCreateCandidate() throws InterruptedException {
			try {
				return eleUtil.getElement(this.sucessMsg).isDisplayed();
			}
			catch(org.openqa.selenium.NoSuchElementException e) {
				System.out.println("success message is not displayed after created  the new customer");
				return false;
			}

		}
		@Step("...click on submit")
		public void clickOnBack() {
			eleUtil.waitForElementPresence(this.back, AppConstants.DEFAULT_SHORT_TIME_OUT);
			eleUtil.doClick(back);
		}
		@Step("...click on search")
		public void clickOnSearch(String searchName) throws InterruptedException {
			Thread.sleep(5000);
			//eleUtil.waitForElementPresence(this.searchButton, AppConstants.DEFAULT_SHORT_TIME_OUT);
			eleUtil.doSendKeys(searchElement, searchName);
		}
		@Step("...click on search")
		public void clickOnSourceAppliedChange() {
			eleUtil.waitForElementPresence(this.sourceApplied, AppConstants.DEFAULT_SHORT_TIME_OUT);
			eleUtil.doClick(sourceApplied);
			eleUtil.selectDropDownIndexByRandomlyIncludingZeroIndex(sourceApplied);
		}
}
