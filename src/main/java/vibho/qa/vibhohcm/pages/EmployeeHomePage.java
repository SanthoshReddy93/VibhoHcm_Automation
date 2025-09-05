package vibho.qa.vibhohcm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v119.input.model.MouseButton;
import org.openqa.selenium.interactions.Actions;

import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class EmployeeHomePage {
	private WebDriver driver;
	private ElementUtil eleUtil; 	//for Utils add this line
	//1. Private By Locators
	private By logoutLink = By.partialLinkText("Logout");
	private By userIcon= By.xpath("//a[@class='hcm-sidebar-menu-profile-list-item-link waves-effect waves-primary hcm-sidebar-menu-profile-list-item-link-profile']");
	private By sideMenuExpander=By.xpath("//button[@class='sidemenu-expand-button']");
	private By dashboard=By.xpath("//a[@data-content='Dashboard']");

	private By attendanceHeading = By.xpath("//h4[text()='Attendance']");
	private By notificationsHeading = By.xpath("//h4[text()='Notifications']");
	private By leaveBalancesHeading = By.xpath("//h4[text()='Leave Balances']");
	private By upcomingBirthdaysHeading = By.xpath("//h4[text()='Upcoming Birthdays']");
	private By workAnniversariesHeading = By.xpath("//h4[text()='Work Anniversaries']");
	private By upcomingHolidayHeading = By.xpath("//h4[text()='Upcoming Holiday']");
	
	private By upcomingHolidayViewAllButton=By.xpath("//h4[text()='Upcoming Holiday']/following-sibling::a[text()='View All ']");
	private By workAnniversariesViewAllButton =By.xpath("//h4[text()='Work Anniversaries']/following-sibling::a[contains(text(),'View All')]");
	private By upcomingBirthdayViewAllButton=By.xpath("//h4[text()='Upcoming Birthdays']/following-sibling::a[contains(text(),'View All')]");
	private By notificationsViewAllButton=By.xpath("//h4[text()='Notifications']/following-sibling::a[contains(text(),'View All')]");
	private By leaveBalancesApplyLeaveButton =By.xpath("//h4[text()='Leave Balances']/following-sibling::a[contains(text(),'Apply Leave')]");


	private By myProfile=By.xpath("//a[@data-content='My Profile']");
	private By timesheet=By.xpath("//a[@data-content='Timesheet']");
	private By attendance=By.xpath("//a[@data-content='Attendance']");
	private By timesheetReport=By.xpath("//a[@data-content='Timesheet Report']");
	private By payslips=By.xpath("//a[@data-content='Payslips']");
	private By otherDocuments=By.xpath("//a[@data-content='Other Documents']");
	private By leaves=By.xpath("//a[@data-content='Leaves']");
	private By workFromHome=By.xpath("//a[@data-content='Work From Home']");
	private By regularization=By.xpath("//a[@data-content='Regularization']");
	private By publicHolidays=By.xpath("//a[@data-content='Public Holidays']");
	private By people=By.xpath("//a[@data-content='People']");
	private By confirmationOfEmployment=By.xpath("//a[@data-content='Confirmation of employment']");
	private By claims=By.xpath("//a[@data-content='Claims']");
	private By resignations=By.xpath("//a[@data-content='Resignation']");
	private By support=By.xpath("(//li[@class='hcm-sidebar-menu-options-list-item'])[17]"); 
	private By notifications=By.xpath("//span[@class='menu-title' and text()='Notifications']");
	private By logoutButton=By.xpath("(//a[@class='text-danger'])[2]");
	private By logoutButton1=By.xpath("(//a[@class='dropdown-item text-danger'])[1]");
	private By userProfile= By.xpath("//button[@class='py-1 hcm-sidebar-menu-options-list-item-link waves-effect waves-primary dropdown-toggle hcm-sidebar-menu-profile-list-item-link-profile']");
	private By userProfile1=By.xpath("//a[@class='hcm-sidebar-menu-profile-list-item-link waves-effect waves-primary hcm-sidebar-menu-profile-list-item-link-profile']");
    private By uploadProfilePic=By.xpath("(//a[text()=' Upload Profile Pic'])[1]");
    private By uploadSignature=By.xpath("(//a[text()=' Upload Signature'])[1]");
	private By chatbot=By.xpath("//div[@id='chatbot']/div/div");
	
	//Change Password Page locators
	private By oldPassword=By.name("old_password");
	private By newPassword=By.name("new_password");
	private By confirmPassword=By.name("confirm_password");
	private By submitButton=By.xpath("//button[text()='Submit']");
	private By passwordUpdatedSuccessMessage=By.xpath("//h2[text()='Password updated successfully...']");
	private By okButton=By.xpath("//button[text()='OK']");

	//2. Create a page constructor
	public EmployeeHomePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}

	//Change password page methods
	@Step("...checking is it change password page or not in Employee home page...")
	public boolean isChangePasswordPage() {
		return !eleUtil.waitForURLContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT,AppConstants.CHANGE_PASSWORD_PAGE_URL_FRACTION_VALUE ).isBlank();
	}
	@Step("...checking is logout link exist in Employee home page...")
	public void changingPasswordForFirstTime(String oldPassword,String newPassword) {
		eleUtil.waitForElementPresence(this.oldPassword, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		eleUtil.doSendKeys(this.oldPassword, oldPassword);
		eleUtil.doSendKeys(this.newPassword, newPassword);
		eleUtil.doSendKeys(this.confirmPassword, newPassword);
		eleUtil.doClick(this.submitButton);
	}

	@Step("...checking password updated success pop-up...")
	public boolean passwordUpdatedSuccessPopUp() {
		return eleUtil.waitForElementVisible(this.passwordUpdatedSuccessMessage, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}

	@Step("...clicking Ok button afterin password updated success pop-up...")
	public void clickOkButton() {
		eleUtil.waitForElementVisible(this.okButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
	}
	//3. Create page actions/Methods
	@Step("...getting Employee Home page title...")
	public String getEmployeeHomePageTitle() {
		String title=eleUtil.waitForTitleContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.EMPLOYEE_HOME_PAGE_TITLE_VALUE);
		return title;
	}
	@Step("...getting Employee Home page url...")
	public String getEmployeeHomePageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.EMPLOYEE_HOME_PAGE_URL_FRACTION_VALUE);
		System.out.println("Employee Home Page URL: "+url);
		return url;
	}
	@Step("...checking is logout link exist in Employee home page...")
	public boolean isLogoutButtonExist() {
		eleUtil.waitForElementPresence(userIcon, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return eleUtil.waitForElementVisible(logoutLink, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	@Step("...checking is attendance card exist in Employee home page...")
	public boolean isAttendanceExist() {
		try {
			return eleUtil.waitForElementVisible(this.attendanceHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@Step("...checking is notifications card exist in Employee home page...")
	public boolean isNotificationsCardExist() {
		try {
			return eleUtil.waitForElementVisible(this.notificationsHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@Step("...checking is Leaves Balances card exist in Employee home page...")
	public boolean isLeavesBalancesCardExist() {
		try {
			return eleUtil.waitForElementVisible(this.leaveBalancesHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@Step("...checking is Work Anniveries card exist in Employee home page...")
	public boolean isWorkAnniversaryCardExist() {
		try {
			return eleUtil.waitForElementVisible(this.workAnniversariesHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@Step("...checking is upcomping  Holidays card exist in Employee home page...")
	public boolean isUpcomingHolidaysCardExist() {
		try {
			return eleUtil.waitForElementVisible(this.upcomingHolidayHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@Step("...checking is upcoming  Birthday card exist in Employee home page...")
	public boolean isUpcomingBirthdayCardExist() {
		try {
			return eleUtil.waitForElementVisible(this.upcomingBirthdaysHeading, AppConstants.DEFAULT_MEDIUM_TIME_OUT)
					.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	@Step("...clicking on view all button in notifcations card in employee home page ...")
	public EmployeeNotificationsPage clickOnNotificationViewallButton() throws InterruptedException {
		eleUtil.scrollToViewElement(this.notificationsViewAllButton);
		Thread.sleep(2000);
		eleUtil.doclickUsingJavaScript(this.notificationsViewAllButton);
		//eleUtil.doClickAfterElementClickable(this.notificationsViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		//eleUtil.waitForElementPresence(this.notificationsViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeNotificationsPage(driver);
	}
	
	@Step("...clicking on apply leaves button in leave balances card in employee home page ...")
	public EmployeeLeavesPage clickOnLeaveBalancesApplyLeaveButton() {
		eleUtil.scrollToViewElement(this.leaveBalancesApplyLeaveButton);
		eleUtil.waitForElementPresence(this.leaveBalancesApplyLeaveButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeLeavesPage(driver);
	}
	
	@Step("...clicking on view all button in upcoming holidays card in employee home page ...")
	public EmployeePublicHolidaysPage clickOnUpcomingHolidaysViewallButton() throws InterruptedException {
		eleUtil.scrollToViewElement(this.upcomingHolidayViewAllButton);
		Thread.sleep(2000);
		eleUtil.doclickUsingJavaScript(this.upcomingHolidayViewAllButton);
		//eleUtil.waitForElementPresence(this.upcomingHolidayViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeePublicHolidaysPage(driver);
	}


	@Step("...clicking on notifications Tab in the sideMenuExpander in employee home page...")
	public EmployeeNotificationsPage clickOnNotificationsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.notifications, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeNotificationsPage(driver);
	}
	@Step("...clicking on resignations Tab in the sideMenuExpander in employee home page...")
	public EmployeeResignationsPage clickOnResignationsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(resignations);
		eleUtil.waitForElementPresence(this.resignations,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeResignationsPage(driver);
	}

	@Step("...clicking logout button in employee home page...")
	public LoginPage clickLogoutButton() {
		eleUtil.waitForElementPresence(this.sideMenuExpander,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(userProfile);
		eleUtil.waitForElementPresence(this.userProfile,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doClick(this.logoutButton);
		return new LoginPage(driver);
	}
	@Step("...clicking logout button in employee home page...")
	public LoginPage clickLogoutButton1() {
		eleUtil.waitForElementPresence(this.sideMenuExpander,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(userProfile);
		eleUtil.waitForElementPresence(this.userProfile,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doClick(this.logoutButton1);
		return new LoginPage(driver);
	}

	@Step("...clicking on myprofile Tab in the sideMenuExpander in employee home page...")
	public EmployeeMyProfilePage clickOnMyProfileTab() {
		//eleUtil.waitForElementPresence(this.sideMenuExpander,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.myProfile,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeMyProfilePage(driver);
	}
	@Step("...clicking on claims Tab in the sideMenuExpander in employee home page...")
	public EmployeeClaimsPage clickOnClaimsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(claims);
		eleUtil.waitForElementPresence(this.claims,AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeClaimsPage(driver);
	}
	@Step("...clicking on other documents Tab in the sideMenuExpander in employee home page...")
	public EmployeeOtherDocumentsPage clickOnOtherDocumentsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(otherDocuments);
		eleUtil.waitForElementPresence(this.otherDocuments, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeOtherDocumentsPage(driver);
	}
	@Step("...clicking on Pay Slips Tab in the sideMenuExpander in employee home page...")
	public EmployeePaySlipsPage clickOnPaySlipsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(payslips);
		eleUtil.waitForElementPresence(this.payslips, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeePaySlipsPage(driver);
	}
	@Step("...clicking on public holidays Tab in the sideMenuExpander in employee home page...")
	public EmployeePublicHolidaysPage clickOnPublicHolidaysTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(publicHolidays);
		eleUtil.waitForElementPresence(this.publicHolidays, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeePublicHolidaysPage(driver);
	}
	@Step("...clicking user profile in employee home page...")
	public void clickOnUserProfileTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(userProfile);
		eleUtil.waitForElementPresence(this.userProfile, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
	}
	@Step("...clicking user profile in employee home page...")
	public void clickOnUserProfile1Tab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(userProfile);
		eleUtil.waitForElementPresence(this.userProfile, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
	}
	@Step("...clicking upload profile pic button in employee home page...")
	public EmployeeUploadProfilePicPage clickOnUploadProfilePicButton() {
		eleUtil.scrollToViewElement(uploadProfilePic);
		eleUtil.waitForElementPresence(this.uploadProfilePic, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeUploadProfilePicPage(driver);
	}
	@Step("...clicking upload signature button in employee home page...")
	public EmployeeUploadSignaturePage clickOnUploadSignatureButton() {
		eleUtil.scrollToViewElement(uploadSignature);
		eleUtil.waitForElementPresence(this.uploadSignature, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeUploadSignaturePage(driver);
	}
	@Step("...clicking on work from home tab in the sideMenuExpander in employee home page...")
	public EmployeeWorkFromHomePage clickOnWrokfromHomeTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(workFromHome);
		eleUtil.waitForElementPresence(this.workFromHome, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeWorkFromHomePage(driver);
	}
	@Step("...clicking on leaves tab in the sideMenuExpander in employee home page...")
	public EmployeeLeavesPage clickOnLeavesTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(leaves);
		eleUtil.waitForElementPresence(this.leaves, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeLeavesPage(driver);
		}
	@Step("...clicking on leaves tab in the sideMenuExpander in employee home page...")
	public EmployeeAttendancePage clickOnAttendanceTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(attendance);
		eleUtil.waitForElementPresence(this.attendance, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeAttendancePage(driver);
	}
	@Step("...clicking on leaves tab in the sideMenuExpander in employee home page...")
	public EmployeeDashboardPage clickOnDashboardTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(dashboard);
		eleUtil.waitForElementPresence(this.dashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeDashboardPage(driver);
	}
	@Step("...clicking on leaves tab in the sideMenuExpander in employee home page...")
	public EmployeeRegularizationPage clickOnRegularizationTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(regularization);
		eleUtil.waitForElementPresence(this.regularization, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeRegularizationPage(driver);
	}
	@Step("...clicking on timesheet tab in the sideMenuExpander in employee home page...")
	public EmployeeTimesheetPage clickOnTimesheetTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(timesheet);
		eleUtil.waitForElementPresence(this.timesheet, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeTimesheetPage(driver);
	}
	@Step("...clicking on timesheet report tab in the sideMenuExpander in employee home page...")
	public EmployeeTimeSheetReportPage clickOntimesheetReportTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.scrollToViewElement(timesheetReport);
		eleUtil.waitForElementPresence(this.timesheetReport, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new EmployeeTimeSheetReportPage(driver);
	}
	@Step("...clicking on support tab in the sideMenuExpander in employee home page...")
	public EmployeeSupportPage clickOnSupportTab() throws InterruptedException {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		Thread.sleep(5000);
		eleUtil.scrollToViewElement(this.support); 
		//eleUtil.waitForElementPresence(this.support, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		//Actions actions = new Actions(driver);
	
		eleUtil.doActionsClick(this.support);
		return new EmployeeSupportPage(driver);
	}
	
}
