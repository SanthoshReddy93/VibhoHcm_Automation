package vibho.qa.vibhohcm.pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminRecruitmentPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By createJobButton=By.xpath("//span[contains(text(),'Create Job')]/parent::a");

	//job details
	private By jobTitle=By.name("job_title");
	private By company=By.name("company_id");
	private By createCompanyButton=By.xpath("//a[@onclick='create_company();']");
	private By companyName=By.name("company_name");
	private By saveButtonForCreatingCompanyName=By.xpath("//button[text()='Save']");
	private By department=By.xpath("//input[@data-role='tagsinput' and @id='department']/preceding-sibling::div/input");
	private By location=By.xpath("//input[@data-role='tagsinput' and @id='location']/preceding-sibling::div/input");
	private By description=By.id("tinymce");
	private By jobDetailsContinueButton=By.xpath("//button[text()='Continue  ']");

	//Job Type
	private By jobTypeFullTime=By.xpath("//input[@id='jobtype-fulltime' and @type='radio']/parent::li");
	private By jobTypePartTime=By.xpath("//input[@id='jobtype-parttime' and @type='radio']/parent::li");
	private By jobTypeInternship=By.xpath("//input[@id='jobtype-internship' and @type='radio']/parent::li");
	private By jobTypeFreelance=By.xpath("//input[@id='jobtype-freelance' and @type='radio']/parent::li");

	private By seniorityLevelFresher=By.xpath("//input[@id='senioritylevel-fresher']/parent::li");
	private By seniorityLevelIntermediate=By.xpath("//input[@id='senioritylevel-intermediate']/parent::li");
	private By seniorityLevelExperienced=By.xpath("//input[@id='senioritylevel-experienced']/parent::li");

	private By industryType=By.xpath("//input[@data-role='tagsinput' and @id='industry_type']/preceding-sibling::div/input");


	private By jobTypeContinueButton=By.xpath("//button[text()='Continue ']");

	//Salary
	private By salaryRangeMonthly=By.xpath("//input[@id='salary-type-monthly']//parent::li");
	private By salaryRangeAnnual=By.xpath("//input[@id='salary-type-annual']//parent::li");
	private By salarySlider=By.xpath("(//div[@class='hcm-rangeslider-component'])[1]");

	private By workExperienceSlider=By.xpath("(//div[@class='hcm-rangeslider-component'])[2]");

	private By salaryContinueButton=By.xpath("//button[text()='Continue  ']");

	//Skills
	private By  skills=By.xpath("//input[@data-role='tagsinput' and @id='skills']/preceding-sibling::div/input");
	private By education=By.xpath("//input[@data-role='tagsinput' and @id='education']/preceding-sibling::div/input");
	private By numberOfOpenings=By.name("number_of_openings");

	private By saveButton=By.xpath("//button[text()='Save ']");
	
	private By successMessage=By.xpath("//h2[text()='Job created successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");
	
	private By listOfApplication=By.xpath("//li[@class='hcm-job-posting-card-number-openings']//a");
	private By application=By.xpath("//li[@class='hcm-job-posting-card-number-openings']//a[text()='0']");
	
	private By searchButton=By.className("expandable-search-label");
	private By searchId=By.id("search");
	private By footerCompanyName=By.xpath("//div[@class='hcm-job-posting-card-footer']/ul/li");
	private By jobHeadear=By.xpath("//div[@class='hcm-job-position-card-header']//h4");
	private By cards=By.xpath("//div[@class='job-position-card-section']/div/div/div");
	private By activeInAactiveButton=By.className("hcm-icon-select");//xpath("//select[@id='act_inact']");
	private By inActiveButton=By.xpath("//li[text()='Inactive']");
	private By applicationsNo=By.xpath("//div[@class='job-position-card-section']//ul/li/h2/a");
	
	//2. Create a page constructor
	public AdminRecruitmentPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//3. Create page actions/Methods
	@Step("...getting admin recruitment page url...")
	public String getAdminRecruitmentPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_RECRUITMENT_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Recruitment Page URL: "+url);
		return url;
	}

	@Step("...clicking create job button ...")
	public void clickCreateJobButton() {
		eleUtil.waitForElementVisible(this.createJobButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.createJobButton);
	}

	@Step("...entering Job title ...")
	public void enterJobTitle(String jobTitle) {
		eleUtil.scrollToViewElement(this.jobTitle);
		eleUtil.waitForElementVisible(this.jobTitle, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.jobTitle, jobTitle);
	}

	@Step("...selecting Company ...")
	public void selectCompany(String company) {
		eleUtil.waitForElementVisible(this.company, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(this.company, company);
	}

	@Step("...clicking create Company button and entering company name and save ...")
	public void clickCreateCompanyButtonAndEnterNameAndClickSave(String companyName) {
		eleUtil.waitForElementVisible(this.createCompanyButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.createJobButton);
		eleUtil.doSendKeys(this.companyName, companyName);
		eleUtil.doClick(this.saveButtonForCreatingCompanyName);
	}

	@Step("...entering departments ...")
	public void enterDepartments(String departments) {
		eleUtil.scrollToViewElement(this.department);
		String[] departmentsArray = departments.split(",");
		for (String department : departmentsArray) {
			eleUtil.waitForElementPresence(this.department, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(department.trim());
			eleUtil.waitForElementPresence(this.department, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(",");
		}
	}

	@Step("...entering locations ...")
	public void enterLocations(String locations) {
		eleUtil.scrollToViewElement(this.department);
		String[] locationsArray = locations.split(",");
		for (String location : locationsArray) {
			eleUtil.waitForElementPresence(this.location, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(location.trim());
			eleUtil.waitForElementPresence(this.location, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(",");
		}
	}

	@Step("...entering Job description ...")
	public void enterJobDescription(String description) {
		// Switch to the iframe
		eleUtil.waitForFrameAndSwitchToItByIDOrName(AppConstants.DEFAULT_MEDIUM_TIME_OUT, "job_description_ifr");
		eleUtil.doSendKeys(this.description, description);
		// Switch back to the main content
		driver.switchTo().defaultContent();    
	}

	@Step("...clicking continue button in job details ...")
	public void clickContinueButtonInJobDetails() {
		eleUtil.scrollToViewElement(this.jobDetailsContinueButton);
		eleUtil.waitForElementVisible(this.jobDetailsContinueButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.jobDetailsContinueButton);
	}

	@Step("...selecting Job Type ...")
	public void selectJobType(String jobType) {
		eleUtil.waitForElementPresence(this.jobTypeFullTime, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.scrollToViewElement(this.jobTypeFullTime);
		if(jobType.equals("Full-Time")) {
			eleUtil.doActionsClick(this.jobTypeFullTime);
		}
		if(jobType.equals("Part-Time")) {
			eleUtil.doActionsClick(this.jobTypePartTime);
		}
		if(jobType.equals("Internship")) {
			eleUtil.doActionsClick(this.jobTypeInternship);
		}
		if(jobType.equals("Freelance")) {
			eleUtil.doActionsClick(this.jobTypeFreelance);
		}
	}

	@Step("...selecting Seniority Level ...")
	public void selectSeniorityLevel(String seniorityLevel) {
		eleUtil.scrollToViewElement(this.seniorityLevelFresher);
		if(seniorityLevel.equals("Fresher")) {
			eleUtil.doActionsClick(this.jobTypeFullTime);
		}
		if(seniorityLevel.equals("Intermediate")) {
			eleUtil.doActionsClick(this.seniorityLevelIntermediate);
		}
		if(seniorityLevel.equals("Experienced")) {
			eleUtil.doActionsClick(this.seniorityLevelExperienced);
		}
	}

	@Step("...entering Industry Type ...")
	public void enterIndustryType(String industryTypes) {
		eleUtil.scrollToViewElement(this.industryType);
		String[] industryTypess = industryTypes.split(",");
		for (String industryType : industryTypess) {
			eleUtil.waitForElementPresence(this.industryType, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(industryType.trim());
			eleUtil.waitForElementPresence(this.industryType, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(",");
		}
	}

	@Step("...clicking continue button in job type ...")
	public void clickContinueButtonInJobType() {
		eleUtil.scrollToViewElement(this.jobTypeContinueButton);
		eleUtil.waitForElementVisible(this.jobTypeContinueButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.jobTypeContinueButton);
	}


	@Step("...selecting salary type ...")
	public void selectSalaryType(String salaryType) {
		eleUtil.scrollToViewElement(this.salaryRangeAnnual);
		if(salaryType.toLowerCase().equals("annual")) {
			eleUtil.doActionsClick(this.salaryRangeAnnual);
		}
		if(salaryType.toLowerCase().equals("monthly")) {
			eleUtil.doActionsClick(this.salaryRangeMonthly);
		}
	}

	@Step("... Handling salary slider")
	public void handleSalarySlider(String minSalaryGiven, String maxSalaryGiven) {
		// Find elements representing min and max salary
		WebElement minSalaryElement = driver.findElement(By.xpath("//h5[@id='min-salary']"));
		WebElement maxSalaryElement = driver.findElement(By.xpath("//h5[@id='max-salary']"));
		// Extract min and max salary values
		String minSalaryString = minSalaryElement.getText().replaceAll("[^\\d]", "");
		String maxSalaryString = maxSalaryElement.getText().replaceAll("[^\\d]", "");
		// Convert salary values to integers
		int minSalary=Integer.parseInt(minSalaryGiven);
		int maxSalary=Integer.parseInt(maxSalaryGiven);
		int currentMinSalary = Integer.parseInt(minSalaryString);
		int currentMaxSalary = Integer.parseInt(maxSalaryString);
		// Assuming offsets are relative to minimum value on the slider
		int minOffset = ((minSalary - currentMinSalary) / 100000)*15;
		int maxOffset = ((maxSalary - currentMaxSalary) / 100000)*15;
		// Use Actions class to perform drag-and-drop (experiment with clickAndHold if needed)
		WebElement minSlider = driver.findElement(By.xpath("(//span[@class='irs-grid']/following-sibling::*[4])[1]"));
		Actions builder = new Actions(driver);
		// Verify element is displayed (optional)
		if (minSlider.isDisplayed()) {
			builder.dragAndDropBy(minSlider, minOffset, 0 )
			.build()
			.perform();
		} else {
			System.out.println("Min salary slider is not visible!"); // Handle visibility issue
		}
		// Use Actions class for max salary slider (dragAndDropBy or clickAndHold)
		WebElement maxSlider = driver.findElement(By.xpath("(//span[@class='irs-grid']/following-sibling::*[5])[1]"));
		// Verify element is displayed (optional)
		if (maxSlider.isDisplayed()) {
			builder.dragAndDropBy(maxSlider, maxOffset, 0)
			.build()
			.perform();
		} else {
			System.out.println("Max salary slider is not visible!"); // Handle visibility issue
		}
	}

	@Step("... Handling Work Experience slider")
	public void handleWorkExperienceSlider(String minExperienceGiven, String maxExperienceGiven) {
		// Find elements representing min and max salary
		WebElement minExperienceElement = driver.findElement(By.xpath("//h5[@id='min-experience']"));
		WebElement maxExperienceElement = driver.findElement(By.xpath("//h5[@id='max-experience']"));
		// Extract min and max salary values
		String minExperienceString = minExperienceElement.getText().split(" ")[0];
		String maxExperienceString = maxExperienceElement.getText().replaceAll("[^\\d]", "").split(" ")[0];
		// Convert salary values to integers
		int minExperience=Integer.parseInt(minExperienceGiven);
		int maxExperience=Integer.parseInt(maxExperienceGiven);
		int currentMinExperience = Integer.parseInt(minExperienceString);
		int currentMaxExperience = Integer.parseInt(maxExperienceString);
		// Assuming offsets are relative to minimum value on the slider
		int minOffset = minExperience*22;
		int maxOffset = maxExperience*22;
		// Use Actions class to perform drag-and-drop (experiment with clickAndHold if needed)
		WebElement minSlider = driver.findElement(By.xpath("(//span[@class='irs-grid']/following-sibling::*[4])[2]"));
		Actions builder = new Actions(driver);

		// Use Actions class for max salary slider (dragAndDropBy or clickAndHold)
		WebElement maxSlider = driver.findElement(By.xpath("(//span[@class='irs-grid']/following-sibling::*[5])[2]"));
		// Verify element is displayed (optional)
		if (maxSlider.isDisplayed()) {
			builder.dragAndDropBy(maxSlider, maxOffset, 0)
			.build()
			.perform();
		} else {
			System.out.println("Max salary slider is not visible!"); // Handle visibility issue
		}

		// Verify element is displayed (optional)
		if (minSlider.isDisplayed()) {
			builder.dragAndDropBy(minSlider, minOffset, 0 )
			.build()
			.perform();
		} else {
			System.out.println("Min salary slider is not visible!"); // Handle visibility issue
		}
	}
	
	@Step("...clicking continue button in salary ...")
	public void clickContinueButtonInSalary() {
		eleUtil.scrollToViewElement(this.salaryContinueButton);
		eleUtil.waitForElementVisible(this.salaryContinueButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.salaryContinueButton);
	}
	
	@Step("...entering skills ...")
	public void enterSkills(String skills) {
		eleUtil.scrollToViewElement(this.skills);
		String[] skillss = skills.split(",");
		for (String skill : skillss) {
			eleUtil.waitForElementPresence(this.skills, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(skill.trim());
			eleUtil.waitForElementPresence(this.skills, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(",");
		}
	}
	
	@Step("...entering education ...")
	public void enterEducation(String education) {
		eleUtil.scrollToViewElement(this.education);
		String[] educations = education.split(",");
		for (String educationn : educations) {
			eleUtil.waitForElementPresence(this.education, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(educationn.trim());
			eleUtil.waitForElementPresence(this.education, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(",");
		}
	}
	
	@Step("...entering number of job openings ...")
	public void enterNumberOfOpenings(String openings) {
		eleUtil.scrollToViewElement(this.numberOfOpenings);
		eleUtil.waitForElementVisible(this.numberOfOpenings, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.numberOfOpenings, openings);
	}
	
	@Step("...clicking save button in skills ...")
	public void clickSaveButtonInSkills() {
		eleUtil.scrollToViewElement(this.saveButton);
		eleUtil.waitForElementVisible(this.saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.saveButton);
	}
	@Step("...getting success message after creating job successfully  ...")
	public String getSuccessMessageAfterCreatingJob() {
		eleUtil.waitForElementVisible(this.successMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.successMessage);
	}
	
	@Step("...clicking Ok button After creating job  ...")
	public void clickOkButton() {
		eleUtil.scrollToViewElement(this.okButton);
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(this.okButton);
	}
	
	// navagite to Jobs  page
		@Step("...clicking on regularization Tab in the attendance  page ...")
		public AdminJobsPage clickOnJobAplications() throws InterruptedException {
//			eleUtil.waitForElementPresence(this.application, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
//			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
//			eleUtil.scrollToViewElement(application);
//			eleUtil.waitForElementPresence(this.application, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();;
//			//eleUtil.doClick(application);
//			eleUtil.waitForElementPresence(this.listOfApplication, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
			List<WebElement> elements=eleUtil.getElements(listOfApplication);
			int size=elements.size()-9;
			System.out.println("elements size="+size);
			Random random = new Random();
			int randomNumber = random.nextInt(size) + 1;
			String randomNumberlatest= Integer.toString(randomNumber);
			System.out.println("randomNumberlatest:"+randomNumberlatest);
			
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement("(//li[@class='hcm-job-posting-card-number-openings']//a)["+randomNumberlatest+"]"));
			eleUtil.scrollToViewElement(By.xpath("(//li[@class='hcm-job-posting-card-number-openings']//a)["+randomNumberlatest+"]"));
			Thread.sleep(5000);
			eleUtil.doClick(By.xpath("(//li[@class='hcm-job-posting-card-number-openings']//a)["+randomNumberlatest+"]"));
			return new AdminJobsPage(driver);
		}
		
		@Step("......click on search Button...")
		public void clickOnSearchButton() throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.doClick(searchButton);
		}
	
		@Step(".... send key to search button....")
		public void sendName(String name) throws InterruptedException {
			eleUtil.doSendKeys(searchId, name);
			driver.findElement(By.id("search")).sendKeys(Keys.ENTER);
			Thread.sleep(5000);
		}
		@Step("...after search button....")
		public int getSizeOfCards() throws InterruptedException {
			Thread.sleep(5000);
			int size=eleUtil.getTotalElementsCount(cards);
			System.out.println("get size="+size);
			return size;
		}
		@Step("......click on active and inactive Button...")
		public void clickOnActiveInactiveButton() throws InterruptedException {
			Thread.sleep(8000);
			eleUtil.doClick(activeInAactiveButton);
		}
		@Step("......click on  inactive Button...")
		public void clickOnInactiveButton() throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.doClick(inActiveButton);
		}
		
		@Step("....get company name on fotter....")
		public String getCompanyNameOfFotter() {
			String companyName=eleUtil.doElementGetText(footerCompanyName);
			System.out.println("companyName="+companyName);
			return companyName;
		}
		@Step("....get company name on fotter....")
		public String getJobNameOnheader() throws InterruptedException {
			Thread.sleep(3000);
			String jobName=eleUtil.doElementGetText(jobHeadear);
			System.out.println("jobHeadear="+jobName);
			return jobName;
		}
		@Step("....get application size on fotter....")
		public String getApplicationNo() throws InterruptedException {
			Thread.sleep(8000);
			String applicationNo=eleUtil.doElementGetText(applicationsNo);
			String num=driver.findElement(By.xpath("//div[@class='job-position-card-section']//ul/li/h2/a")).getText();
			System.out.println("value="+num);
			System.out.println("applicationsNo="+applicationsNo);
			return num;
		}
		@Step("...click on application ....")
		public void clickOnApplication() throws InterruptedException {
			Thread.sleep(5000);
			eleUtil.doClick(applicationsNo);
		}


}
