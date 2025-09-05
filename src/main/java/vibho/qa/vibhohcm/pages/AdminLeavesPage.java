package vibho.qa.vibhohcm.pages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminLeavesPage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By leavesTab=By.xpath("//a[contains(text(), 'Leaves')]");
	private By publicHolidaysTab=By.xpath("//a[contains(text(), 'Public Holidays')]");
	private By workFromHomeHistoryButton=By.xpath("//span[contains(text(),'Work from home history')]/parent::a");
	private By leaveHistoryButton=By.xpath("//span[contains(text(),'Leaves history')]/parent::a");
	private By addLeaveButton=By.xpath("//span[contains(text(),'Add Leave')]/parent::a");

	private By expandableSearchIcon=By.className("expandable-search-label");
	private By searchBar=By.xpath("//input[@name=\"search\"]");

	//add Leave
	private By employeeSelector= By.xpath("//select[@name='emp_id']");
	private By leaveFromDate=By.xpath("//input[@id='period_from']");
	private By leaveToDate=By.xpath("//input[@id='period_to']");
	private By leaveType=By.id("leave_type_id");
	private By selectingLeaveType= By.xpath("//ul[@id='select2-leave_type_id-results']/li[text()='Sick Leave']");

	private By totalLeaves=By.xpath("//h4[text()='Sick Leave']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='leaves_count[]']");
	private By frequencyLeaves=By.xpath("//h4[text()='Sick Leave']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']");
	private By noOfEveryFrequencyLeaves=By.xpath("//h4[text()='Sick Leave']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='no_of_every_months_leaves_count[]']");


	private By saveButton=By.xpath("//button[text()='Save']");

	private By leavesSuccessMessage=By.xpath("//h2[contains(text(),'Leaves added successfully...')]");
	private By okButton=By.xpath("//button[text()='OK']");

	private By rowSize=By.xpath("//table[@id='datatable']//tr");
	private By backButton=By.xpath("  //li[@class='hcm-page-subheader-menu-item']/a");


	//2. Create a page constructor
	public AdminLeavesPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line

	}
	//3. Create page actions/Methods
	@Step("...clicking on admin Leaves Tab...")
	public void clickLeavesTab() {
		eleUtil.waitForElementPresence(leavesTab, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(leavesTab);
	}
	@Step("...getting admin Leaves page url...")
	public String getAdminLeavesPageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_LEAVES_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Leaves Page URL: "+url);
		return url;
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

	//work from home history page
	@Step("...clicking on Work from home history button in the  in admin leaves page...")
	public AdminWorkFromHomeHistoryPage clickOnWorkFromHomeHistoryButton() {
		eleUtil.waitForElementPresence(this.workFromHomeHistoryButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminWorkFromHomeHistoryPage(driver);
	}

	//leave history page
	@Step("...clicking on Leaves history button in the  in admin leaves page...")
	public AdminLeavesHistoryPage clickOnLeavesHistoryButton() {
		eleUtil.waitForElementPresence(this.leaveHistoryButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminLeavesHistoryPage(driver);
	}

	//Add leaves

	@Step("...clicking Add Leave button...")
	public void clickAddLeaveButton() {
		eleUtil.waitForElementPresence(addLeaveButton, AppConstants.DEFAULT_LONG_TIME_OUT);
		eleUtil.doClick(addLeaveButton);
	}

	@Step("...selecting employee to assign leaves...")
	public void selectEmployeeToAssignLeaves(String employee) {
		eleUtil.doSelectDropDownByVisibleText(this.employeeSelector, employee);
	}

	@Step("...selecting employee to assign leaves by index...")
	public void selectEmployeeToAssignLeavesByIndex(int index) {
		eleUtil.doSelectDropDownByIndex(this.employeeSelector, index);
	}


	@Step("...selecting employee to assign leaves by choosing index randomly...")
	public void selectEmployeeToAssignLeavesByChoosingIndexRandomly() {
		eleUtil.selectDropDownIndexByRandomlyExcludingZeroIndex(this.employeeSelector);
	}

	@Step("...selecting leaves period from date ...")
	public void selectLeavesFromDate(String leavesFromDate) {
		eleUtil.waitForElementVisible(this.leaveFromDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(leavesFromDate);
	}
	@Step("...selecting leaves period to date ...")
	public void selectLeavesToDate(String leavesToDate) {
		eleUtil.waitForElementVisible(this.leaveToDate, AppConstants.DEFAULT_SHORT_TIME_OUT ).click();
		eleUtil.selectCalenderDate(leavesToDate);
	}

	@Step("...selecting leave type ...")
	public void selectLeaveType(String leaveType) {
		eleUtil.waitForElementVisible(this.leaveType, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSelectDropDownByVisibleText(this.leaveType, leaveType);
	}

	@Step("...selecting leave type by Index ...")
	public void selectLeaveTypeByIndex(int index) {
		eleUtil.waitForElementVisible(this.leaveType, AppConstants.DEFAULT_SHORT_TIME_OUT );
		eleUtil.doSelectDropDownByIndex(this.leaveType, index);
	}

	@Step("...getting selected leave type ...")
	public List<String> gettingSelectedLeaveType() {
		Select dropdown = new Select(eleUtil.getElement(this.leaveType));
		// Get the selected option
		List<WebElement> selectedOptions = dropdown.getAllSelectedOptions();

		List<String> selectedValues = new ArrayList<>();
		for (WebElement option : selectedOptions) {
			selectedValues.add(option.getText());
		}
		return selectedValues;
	}

	@Step("...entering search key in search bar...")
	public void enterTotalLeaves(String leaveType, String totalLeaves) {
		eleUtil.waitForElementVisible(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='leaves_count[]']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='leaves_count[]']"), totalLeaves);
	}

	@Step("...selecting frequency of leaves ...")
	public void selectFrequencyLeaves(String leaveType, String frequencyLeavesType) {
		eleUtil.scrollToViewElement(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"));
		eleUtil.waitForElementVisible(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"), AppConstants.DEFAULT_SHORT_TIME_OUT);
		eleUtil.doSelectDropDownByVisibleText(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"), frequencyLeavesType);
	}

	@Step("...selecting frequency of leaves by index ...")
	public void selectFrequencyLeavesByIndex(String leaveType, int index) {
		eleUtil.scrollToViewElement(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"));
		eleUtil.waitForElementVisible(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"), AppConstants.DEFAULT_SHORT_TIME_OUT);
		eleUtil.doSelectDropDownByIndex(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/select[@name='no_of_every_months[]']"), index);
	}

	@Step("...entering no of frequency Leaves...")
	public void enterNoOfFrequencyLeaves(String leaveType, String frequencyOfLeaves) {
		eleUtil.waitForElementVisible(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='no_of_every_months_leaves_count[]']"), AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(By.xpath("//h4[text()='"+leaveType+"']/ancestor::div[@class='col-12']/following-sibling::div/div/input[@name='no_of_every_months_leaves_count[]']"), frequencyOfLeaves);
	}

	@Step("...clicking Save Button in leaves...")
	public void clickSaveButton() {
		eleUtil.waitForElementVisible(saveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(saveButton);
	}

	@Step("...getting success message successfully adding leaves...")
	public String getSuccessMessageAfterAddingLeaves() {
		eleUtil.scrollToViewElement(this.leavesSuccessMessage);
		eleUtil.waitForElementVisible(this.leavesSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.doElementGetText(this.leavesSuccessMessage);
	}

	@Step("... checking success message displayed after saving the add leaves")
	public boolean isSuccessMessageDisplayedAddingLeaves() {
		try {
			return eleUtil.getElement(this.leavesSuccessMessage).isDisplayed();
		}
		catch(org.openqa.selenium.NoSuchElementException e) {
			System.out.println("success message is not displayed after saving the add leaves");
			return false;
		}

	}

	@Step("...clicking OK Button in leaves...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doClick(okButton);
	}

	@Step("... checking error message You have already used this dates between leaves displayed after saving the add leaves")
	public boolean isErrorMessageDisplayedAddingLeavesForAlreadyAddedDates() {
		try {
			return eleUtil.getElement(this.leavesSuccessMessage).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("error message is not displayed for alread added dates after saving the add leaves");
			return false;
		}

	}

	///////.......for reports.........////
	@Step("..get column size...")
	public int getRowSize() {
		List<WebElement> elements=eleUtil.getElements(this.rowSize);
		int rowSize=(elements.size()-1);
		return rowSize;
	}

	@Step("...get the leave balance....")
	public String getBalanceLeaves(String columnName,String empName) throws InterruptedException {
		Thread.sleep(3000);
		int rowSize=getRowSize();
		System.out.println("print row size"+rowSize);
		int viewCount=1;
		int balanceLeaves=0;
		for(int i=1;i<=rowSize;i++) {
			Thread.sleep(3000);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					driver.findElement(By.xpath("(//a[text()=' View'])["+viewCount+"]")));
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//a[text()=' View'])["+viewCount+"]")).click();
			viewCount=viewCount+2;
			List<WebElement> elements=eleUtil.getElements(this.rowSize);
			int leaveTypeRows=(elements.size()-1);
			for(int j=1; j<=leaveTypeRows ; j++) {
				Thread.sleep(3000);
				String LaveName=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[1]")).getText();
				System.out.println("leaveName="+LaveName);
				System.out.println("column name= "+columnName);
				if(columnName.equalsIgnoreCase(LaveName)) {
					String availableLeavs=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[6]")).getText();
					balanceLeaves=balanceLeaves+Integer.valueOf(availableLeavs);//-Integer.valueOf(utalizedLeavs);
					System.out.println(LaveName+"="+balanceLeaves);
					break;

				}else continue;
			}
			Thread.sleep(3000);
			driver.findElement(By.xpath("//li[@class='hcm-page-subheader-menu-item']/a")).click();
			clickExpandableSearchButton();
			Thread.sleep(3000);
			System.out.println("employee name ="+empName);
			enterSearchKeyInSearchBar(empName);
			Thread.sleep(3000);
		}
		return String.valueOf(balanceLeaves);
	}

	@Step("......get leave closing balance days....")
	public String getLeaveClosingBalanceDaysInTimePeriod(String fromDate,String toDate) throws InterruptedException {
		Thread.sleep(3000);
		int rowSize=getRowSize();
		System.out.println("print row size"+rowSize);
		int viewCount=1;
		int closingBalanceLeaves=0;
		String periodFromDate=null;
		String periodToDate=null;
		for(int i=1;i<=rowSize;i++) {
			Thread.sleep(3000);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")));
			Thread.sleep(3000);
			periodFromDate=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")).getText();
			periodToDate=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[3]")).getText();
			if((periodFromDate.equalsIgnoreCase(periodFromDate)) & (periodToDate.equalsIgnoreCase(toDate))) {
				driver.findElement(By.xpath("(//a[text()=' View'])["+viewCount+"]")).click();
				viewCount=viewCount+2;
				break;
			}else continue;
		}
		List<WebElement> elements=eleUtil.getElements(this.rowSize);
		int leaveTypeRows=(elements.size()-1);
		for(int j=1; j<=leaveTypeRows ; j++) {
			Thread.sleep(3000);
			String leaveTotal=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[2]")).getText();
			String leavesUtalized=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[5]")).getText();
			closingBalanceLeaves=closingBalanceLeaves+(Integer.valueOf(leaveTotal)-Integer.valueOf(leavesUtalized));
			System.out.println("closingBalanceLeaves in leaves page ="+closingBalanceLeaves);
		}
		return String.valueOf(closingBalanceLeaves);
	}
	@Step("...get leaves balance depends on leaves type..... ")
	public boolean getLeavetypeBalance(String empName,String ln,String tl,String ul,String al) throws InterruptedException, ParseException {
		Thread.sleep(3000);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("d-MMM-yyyy");  
		LocalDate now = LocalDate.now(); 
		int lTotal=0;
		int lUtalized=0;
		int lAvilable=0;
		boolean value=false;
		int rowSize=getRowSize();
		String leaveName=null;
		System.out.println("print row size"+rowSize);
		int viewCount=-1;
		int closingBalanceLeaves=0;
		String periodFromDate=null;
		String periodToDate=null;
		List<String> listleaves=null;
		for(int i=1;i<=rowSize;i++) {
			Thread.sleep(3000);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")));
			Thread.sleep(3000);
			periodFromDate=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[2]")).getText();
			periodToDate=driver.findElement(By.xpath("//table[@id='datatable']//tr["+i+"]/td[3]")).getText();
			System.out.println("periodFromDate="+periodFromDate);
			System.out.println("periodToDate+"+periodToDate);
			SimpleDateFormat formatter=new SimpleDateFormat("d-MMM-yyyy");
			Date fromDate=formatter.parse(periodFromDate);
			Date toDate=formatter.parse(periodToDate);
			Date date=formatter.parse(dtf.format(now));
			//Date date=formatter.parse(todayDate);
			System.out.println("fromDate="+fromDate);
			System.out.println("toDate+"+toDate);
			System.out.println("date="+date);
			viewCount=viewCount+2;
			if(date.after(fromDate) && date.before(toDate)) {
				driver.findElement(By.xpath("(//a[text()=' View'])["+viewCount+"]")).click();
				//viewCount=viewCount+2;
				List<WebElement> elements=eleUtil.getElements(this.rowSize);
				int leaveTypeRows=(elements.size()-1);
				for(int j=1; j<=leaveTypeRows ; j++) {
					Thread.sleep(3000);
					leaveName=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[1]")).getText();
					System.out.println("leaveName = "+leaveName);
					if(ln.equalsIgnoreCase(leaveName)) {
						String leaveTotal=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[2]")).getText();
						String leavesUtalized=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[5]")).getText();
						String leavesAvailed=driver.findElement(By.xpath("//table[@id='datatable']//tr["+j+"]/td[6]")).getText();
						System.out.println("leaveTotal = "+leaveTotal);
						System.out.println("leavesUtalized = "+leavesUtalized);
						System.out.println("leavesAvailed = "+leavesAvailed);
						lTotal=lTotal+Integer.valueOf(leaveTotal);
						lUtalized=lUtalized+Integer.valueOf(leavesUtalized);
						lAvilable=lAvilable+Integer.valueOf(leavesAvailed);
						System.out.println("leaveTotal = "+lTotal);
						System.out.println("leavesUtalized = "+lUtalized);
						System.out.println("leavesAvailed = "+lAvilable);
						if((tl.equalsIgnoreCase(String.valueOf(lTotal))) &&	(ul.equalsIgnoreCase(String.valueOf(lUtalized))) 
								//&& (al.equalsIgnoreCase(leavesAvailed))
								) {
							value=true;
							System.out.println("value in leaves = "+value);

						}else {
							value=false;
							System.out.println("value in leaves = "+value);
						}
						break;
					}else continue;
				}
				clickOnBackButton();
				if(!(ln.equalsIgnoreCase(leaveName))) {

					clickExpandableSearchButton();
					Thread.sleep(3000);
					System.out.println("employee name ="+empName);
					enterSearchKeyInSearchBar(empName);
					Thread.sleep(3000);
				}else break;
			} 
		}
		return value;
	}
	@Step("...clcik On back button....")
	public void clickOnBackButton() {

		eleUtil.doClick(backButton);
	}

	//public holidays page
	@Step("...clicking On Public holidays tab  in Leaves page ...")
	public AdminPublicHolidaysPage clickOnPublicHolidaysTab() {
		eleUtil.waitForElementPresence(this.publicHolidaysTab, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminPublicHolidaysPage(driver);

	}


}
