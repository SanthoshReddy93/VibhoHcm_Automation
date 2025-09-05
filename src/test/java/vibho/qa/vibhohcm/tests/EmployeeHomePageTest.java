package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.constants.AppConstants;

public class EmployeeHomePageTest extends BaseTest {
	@BeforeClass
	public void runThisTest() {
		employeeHomePage = loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(),
				prop.getProperty("employeePassword").trim());
	}

	@BeforeMethod
	public void navigateToHomePage() {
		employeeHomePage.clickOnDashboardTab();
	}
	
	@Severity(SeverityLevel.TRIVIAL)
    @Description("...testing the url of the employee Home page...")
    @Test(priority = 1)
    public void EmployeeHomePageURLTest() {
        String actualURL = employeeHomePage.getEmployeeHomePageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.EMPLOYEE_HOME_PAGE_URL_FRACTION_VALUE));
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing attendance card available or not in employee  dashboard...")
    @Test(priority = 2)
    public void attendanceCardExist() {
        Assert.assertTrue(employeeHomePage.isAttendanceExist());
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing leave balance card available or not in employee  dashboard...")
    @Test(priority = 3)
    public void leaveBalanceCardExist() {
        Assert.assertTrue(employeeHomePage.isLeavesBalancesCardExist());
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing notifications card available or not in employee  dashboard...")
    @Test(priority = 4)
    public void notificationsCardExist() {
        Assert.assertTrue(employeeHomePage.isNotificationsCardExist());
    }
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing upcoming birthday card available or not in employee  dashboard...")
    @Test(priority = 5)
    public void upcomingBirthdayCardCardExist() {
        Assert.assertTrue(employeeHomePage.isUpcomingBirthdayCardExist());
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing upcoming holiday card available or not in employee  dashboard...")
    @Test(priority = 6)
    public void upcomingHolidayCardExist() {
        Assert.assertTrue(employeeHomePage.isUpcomingHolidaysCardExist());
    }
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing workAnniversary card available or not in employee  dashboard...")
    @Test(priority = 7)
    public void workAnniversaryCardExist() {
        Assert.assertTrue(employeeHomePage.isWorkAnniversaryCardExist());
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on Apply Leave in Leave Balance card, is it navigating to Leaves  page or not  in employee  dashboard...")
    @Test(priority = 8 )
    public void applyLeaveButtonIsNavigating() {
        employeeLeavesPage = employeeHomePage.clickOnLeaveBalancesApplyLeaveButton();
        String actualURL = employeeLeavesPage.getLeavesPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.EMPLOYEE_LEAVES_PAGE_URL_FRACTION_VALUE));
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on view all in Notifications card, is it navigating to Notifications  page or not  in employee  dashboard...")
    @Test(priority = 9 )
    public void viewAllButtonForNotificationsIsNavigating() throws InterruptedException {
        employeeNotificationsPage = employeeHomePage.clickOnNotificationViewallButton();
        String actualURL = employeeNotificationsPage.getNotificationsPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.EMPLOYEE_NOTIFICATIONS_PAGE_URL_FRACTION_VALUE));
    }
	
	@Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on view all in upcoming holiday card, is it navigating to public holiday  page or not  in employee  dashboard...")
    @Test(priority = 10 )
    public void viewAllButtonForUpcomingHolidayIsNavigating() throws InterruptedException {
        employeePublicHolidaysPage = employeeHomePage.clickOnUpcomingHolidaysViewallButton();
        String actualURL = employeePublicHolidaysPage.getPublicHolidayPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.EMPLOYEE_PUBLIC_HOLIDAY_PAGE_URL_FRACTION_VALUE));
    }

}
