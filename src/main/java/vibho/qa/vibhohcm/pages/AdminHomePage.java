	package vibho.qa.vibhohcm.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import io.qameta.allure.Step;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.utils.ElementUtil;

public class AdminHomePage {
	private WebDriver driver;	
	private ElementUtil eleUtil; //for Utils add this line
	//1. Private By Locators
	private By logoutLink = By.partialLinkText("Logout");
	
	//dashboard cards
	private By totalEmployeeCount=By.xpath("//p[text()='Total Employees']");
	private By onLeaveCount=By.xpath("//p[text()='On Leave']");
	private By totalClientsCount=By.xpath("//p[text()='Total Clients']");
	private By workFromHomeCount=By.xpath("//p[text()='Work From Home']");
	private By configurationMenuButtonOnDashboard=By.xpath("//a[text()='Configuration Menu']");
	private By attendanceReport=By.xpath("//h4[text()='Attendance Report']");
	private By upcomingHoliday=By.xpath("//h4[text()='Upcoming Holiday']");
	private By upcomingHolidayViewAllButton=By.xpath("//h4[text()='Upcoming Holiday']/following-sibling::a[text()='View All ']");
	private By notificationsOnDashboard=By.xpath("//h4[text()='Notifications']");
	private By notificationsViewAllButton=By.xpath("//h4[text()='Notifications']/following-sibling::a[text()='View All ']");
	
	//sidebar
	private By sideMenuExpander=By.xpath("//button[@class='sidemenu-expand-button']");
	private By dashboard=By.xpath("//a[@data-content='Dashboard']");
	private By employee=By.xpath("//a[@data-content='Employee']");
	private By crm=By.xpath("//a[@data-content='CRM']");
	private By templates=By.xpath("//a[@data-content='Templates']");
	private By resignations=By.xpath("//a[@data-content='Resignations']");
	private By timesheet=By.xpath("//a[@data-content='Timesheet']");
	private By attendance=By.xpath("//a[@data-content='Attendance']");
	private By leaves=By.xpath("//a[@class='hcm-btn hcm-btn-primary hcm-btn-hasicon waves-effect waves-light']");
	private By payroll=By.xpath("//a[@data-content='Payroll']");
	private By assets=By.xpath("//a[@data-content='Assets']");
	private By claims=By.xpath("//a[@data-content='Claims']");
	private By recruitment=By.xpath("//a[@data-content='Recruitment']");
	private By purchaseOrders=By.xpath("//a[@data-content='Purchase Orders']");
	private By reports=By.xpath("//a[@data-content='Reports']");
	private By configurationMenu=By.xpath("//a[@data-content='Configuration Menu']");
	private By roleManagement=By.xpath("//a[@data-content='Role Management']");
	private By settings=By.xpath("//a[@data-content='Settings']");
	private By logs=By.xpath("//a[@data-content='Logs']");
	private By support=By.xpath("//button[text()='Support']");
	private By notifications=By.xpath("//span[@class='menu-title' and text()='Notifications']");
	private By userIcon= By.xpath("//a[@class='hcm-sidebar-menu-profile-list-item-link waves-effect waves-primary hcm-sidebar-menu-profile-list-item-link-profile']");
	private By logoutButton=By.xpath("(//a[@class='text-danger'])[2]");

	//2. Create a page constructor
	public AdminHomePage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver); //for Utils add this line
	}
	//3. Create page actions/Methods
	@Step("...getting Admin Home page title...")
	public String getAdminHomePageTitle() {
		String title=eleUtil.waitForTitleContainsAndFetch(AppConstants.DEFAULT_MEDIUM_TIME_OUT, AppConstants.ADMIN_HOME_PAGE_TITLE_VALUE);
		System.out.println("Admin Home Page Title: "+title);
		return title;
	}
	@Step("...getting Admin Home page url...")
	public String getAdminHomePageURL() {
		String url=eleUtil.waitForURLContainsAndFetch(10, AppConstants.ADMIN_HOME_PAGE_URL_FRACTION_VALUE);
		System.out.println("Admin Home Page URL: "+url);
		return url;
	}
	@Step("...checking is logout link exist in admin home page...")
	public boolean isLogoutLinkExist() {
		eleUtil.waitForElementPresence(userIcon, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return eleUtil.waitForElementVisible(logoutLink, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...clicking logout button in admin home page...")
	public LoginPage clickLogoutButton() {
		eleUtil.waitForElementPresence(userIcon, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.doClick(this.logoutButton);
		return new LoginPage(driver);
	}

	@Step("...checking is Total Employee count Card exist in admin home page...")
	public boolean isTotalEmployeeCountExist() {
		eleUtil.waitForElementPresence(this.totalEmployeeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.totalEmployeeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Total On Leave count Card exist in admin home page...")
	public boolean isTotalOnLeaveCountExist() {
		eleUtil.waitForElementPresence(this.onLeaveCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.onLeaveCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Total Clients count Card exist in admin home page...")
	public boolean isTotalClientsCountExist() {
		eleUtil.waitForElementPresence(this.totalClientsCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.totalClientsCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Total Work From Home count Card exist in admin home page...")
	public boolean isTotalWorkFromHomeCountExist() {
		eleUtil.waitForElementPresence(this.workFromHomeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.workFromHomeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is configuration menu exist in admin home page...")
	public boolean isConfigurationMenuButtonExist() {
		eleUtil.waitForElementPresence(this.configurationMenuButtonOnDashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.configurationMenuButtonOnDashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Attendance Report Card exist in admin home page...")
	public boolean isAttendanceReportExist() {
		eleUtil.waitForElementPresence(this.attendanceReport, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.attendanceReport, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Upcoming Holiday Card exist in admin home page...")
	public boolean isUpcomingHolidayCardExist() {
		eleUtil.waitForElementPresence(this.upcomingHoliday, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.upcomingHoliday, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Upcoming Holiday Card view all button exist in admin home page...")
	public boolean isUpcomingHolidayCardViewAllButtonExist() {
		eleUtil.waitForElementPresence(this.upcomingHolidayViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.upcomingHolidayViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is notifications Card exist in admin home page...")
	public boolean isNotificationsCardExist() {
		eleUtil.waitForElementPresence(this.notificationsOnDashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.notificationsOnDashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	@Step("...checking is Notifications Card view all button exist in admin home page...")
	public boolean isNotificationsCardViewAllButtonExist() {
		eleUtil.waitForElementPresence(this.notificationsViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
		return eleUtil.waitForElementVisible(this.notificationsViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	}
	
	//clicking dashboard cards
	
	@Step("...clicking on Dashboard Total Employee card count in admin home page ...")
	public AdminEmployeePage clickOnTotalEmployeesCountCard() {
		
		eleUtil.waitForElementPresence(this.totalEmployeeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminEmployeePage(driver);
		
	}
	@Step("...clicking on Dashboard On Leave card count in admin home page ...")
	public AdminLeavesHistoryPage clickOnLeaveCountCard() {
	
		eleUtil.waitForElementPresence(this.onLeaveCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminLeavesHistoryPage(driver);
	
	}
	
	@Step("...clicking on Dashboard On Total Clients card count in admin home page ...")
	public AdminClientManagementPage clickOnTotalClientsCard() {

		eleUtil.waitForElementPresence(this.totalClientsCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminClientManagementPage(driver);
		
	}
	
	@Step("...clicking on Dashboard On Work from home card count in admin home page ...")
	public AdminWorkFromHomeHistoryPage clickOnWorkFromHomeCountCard() {
		eleUtil.waitForElementPresence(this.workFromHomeCount, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminWorkFromHomeHistoryPage(driver);
	
	}
	
	@Step("...clicking on Dashboard On upcoming holiday view all button in admin home page ...")
	public AdminPublicHolidaysPage clickOnUpcomingHolidayViewAllButton() {
		eleUtil.scrollToViewElement(this.upcomingHolidayViewAllButton);
		eleUtil.doActionsClick(this.upcomingHolidayViewAllButton);
		return new AdminPublicHolidaysPage(driver);
	}
	
	@Step("...clicking on Dashboard On notifications page view all button in admin home page ...")
	public AdminNotificationsPage clickOnNotificationsViewAllButton() {
		eleUtil.waitForElementPresence(this.notificationsViewAllButton, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminNotificationsPage(driver);
	}
	
	
	
	//sidebar methods
	@Step("...clicking on Dashboard in the sideMenuExpander in admin home page...")
	public void clickOnDashboardTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(dashboard, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
	}
	
	@Step("...clicking on Employee tab in the sideMenuExpander in admin home page...")
	public AdminEmployeePage clickOnEmployeeTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(employee, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminEmployeePage(driver);
	}
	
	@Step("...clicking on Leaves Tab in the sideMenuExpander in admin home page...")
	public AdminLeavesPage clickOnLeavesTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(leaves, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminLeavesPage(driver);
	}
	
	@Step("...clicking on Payroll Tab in the sideMenuExpander in admin home page...")
	public AdminPayrollPage clickOnPayrollTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(payroll, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminPayrollPage(driver);
	}
	
	@Step("...clicking on Asset Tab in the sideMenuExpander in admin home page...")
	public AdminAssetsPage clickAssetTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(assets, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminAssetsPage(driver);
	}
	
	@Step("...clicking on recruitment Tab in the sideMenuExpander in admin home page...")
	public AdminRecruitmentPage clickRecruitmentTab() {
		eleUtil.waitForElementPresence(sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(recruitment, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminRecruitmentPage(driver);
	}
	
	@Step("...clicking on Configuration Menu Tab in the sideMenuExpander in admin home page...")
	public AdminConfigurationMenuPage clickOnConfigurationMenuTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.configurationMenu, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminConfigurationMenuPage(driver);
	}
	
	@Step("...clicking on role management Tab in the sideMenuExpander in admin home page...")
	public AdminRoleManagementPage clickOnRoleManagementTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.roleManagement, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminRoleManagementPage(driver);
	}
	
	@Step("...clicking on purchase orders Tab in the sideMenuExpander in admin home page...")
	public AdminPurchaseOrdersPage clickOnPurchaseOrdersTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.purchaseOrders, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminPurchaseOrdersPage(driver);
	}
	
	@Step("...clicking on notifications Tab in the sideMenuExpander in admin home page...")
	public AdminNotificationsPage clickOnNotificationsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.notifications, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminNotificationsPage(driver);
	}
	@Step("...clicking on attendance Tab in the sideMenuExpander in admin home page...")
	public AdminAttendancePage clickOnAttendanceTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.attendance, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminAttendancePage(driver);
	}
	@Step("...clicking on templated Tab in the sideMenuExpander in admin home page...")
	public AdminTemplatesPage clickOnTemplatesTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.templates, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminTemplatesPage(driver);
	}
	@Step("...clicking on claims Tab in the sideMenuExpander in admin home page...")
	public AdminClaimsPage clickOnClaimsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.claims, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminClaimsPage(driver);
	}
	@Step("...clicking on resignations Tab in the sideMenuExpander in admin home page...")
	public AdminResignationsPage clickOnResignationsTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.resignations, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminResignationsPage(driver);
	}
	@Step("...clicking on timesheet Tab in the sideMenuExpander in admin home page...")
	public AdminTimesheetPage clickOnTimeSheetTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.timesheet, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminTimesheetPage(driver);
	}
	@Step("...clicking on CRM Tab in the sideMenuExpander in admin home page...")
	public AdminCRMLeadPage clickOnCRMTab() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.crm, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminCRMLeadPage(driver);
	}
	@Step("...clicking on support Tab in the sideMenuExpander in admin home page...")
	public AdminSupportPage clickOnSupprt() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.support, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminSupportPage(driver);
	}
	@Step("...clicking on payroll Tab in the sideMenuExpander in admin home page...")
	public AdminPayrollPage clickOnPayRoll() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.payroll, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminPayrollPage(driver);
	}
	@Step("...clicking on Reports Tab in the sideMenuExpander in admin home page...")
	public AdminReportsPage clickOnReports() {
		eleUtil.waitForElementPresence(this.sideMenuExpander, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		eleUtil.waitForElementPresence(this.reports, AppConstants.DEFAULT_MEDIUM_TIME_OUT).click();
		return new AdminReportsPage(driver);
	}
		
	
	
	
	//		public boolean isSearchExist() {
	//			return eleUtil.waitForElementVisible(search, AppConstants.DEFAULT_MEDIUM_TIME_OUT).isDisplayed();
	//		}
	//		public List<String> getAccountsPageHeadersList() {
	//			List<WebElement> accHeadersList=eleUtil.waitForElementsVisible(accsHeaders, AppConstants.DEFAULT_MEDIUM_TIME_OUT);
	//			List<String> accHeadersValueList= new ArrayList<String>();
	//			for(WebElement e:accHeadersList) {
	//				String text=e.getText();
	//				accHeadersValueList.add(text);		
	//			}
	//			return accHeadersValueList;
	//			
	//		}
	//		
	//		public SearchPage performSearch(String searchKey) {
	//			if(isSearchExist()) {
	//				eleUtil.doSendKeys(search, searchKey);
	//				eleUtil.doClick(searchIcon);
	//				return new SearchPage(driver);
	//			}
	//			else {
	//				System.out.println("Search field is not present on the page");
	//				return null;
	//			}
	//			
	//		}

}
