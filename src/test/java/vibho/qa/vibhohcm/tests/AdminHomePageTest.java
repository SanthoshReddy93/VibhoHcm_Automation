package vibho.qa.vibhohcm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import vibho.qa.vibhohcm.base.BaseTest;
import vibho.qa.vibhohcm.constants.AppConstants;
import vibho.qa.vibhohcm.pages.AdminNotificationsPage;

@Epic("EPIC-100: design Home page for vibhohcm")
@Story("US-Login: 101: design Home page features for vibhohcm ")
public class AdminHomePageTest extends BaseTest {

    
    @BeforeClass
    public void runThisTest() {
        adminHomePage = loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
    }

    @BeforeMethod
    public void navigateToHomePage() {
        adminHomePage.clickOnDashboardTab();
    }

    @Severity(SeverityLevel.TRIVIAL)
    @Description("...testing the url of the Home page...")
    @Test(priority = 1)
    public void AdminHomePageURLTest() {
        String actualURL = adminHomePage.getAdminHomePageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_HOME_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing Total employee count card available or not in admin  dashboard...")
    @Test(priority = 2)
    public void totalEmployeeCountCardExist() {
        Assert.assertTrue(adminHomePage.isTotalEmployeeCountExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing Total on leave count card available or not in admin  dashboard...")
    @Test(priority = 3)
    public void totalOnLeaveCountCardExist() {
        Assert.assertTrue(adminHomePage.isTotalOnLeaveCountExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing Total clients count card available or not in admin  dashboard...")
    @Test(priority = 4)
    public void totalClientsCountCardExist() {
        Assert.assertTrue(adminHomePage.isTotalClientsCountExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing Total work from home count card available or not in admin  dashboard...")
    @Test(priority = 5)
    public void totalWorkFromHomeCountCardExist() {
        Assert.assertTrue(adminHomePage.isTotalWorkFromHomeCountExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing Attendance Report card available or not in admin  dashboard...")
    @Test(priority = 6)
    public void attendanceReportCardExist() {
        Assert.assertTrue(adminHomePage.isAttendanceReportExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing upcoming holiday card available or not in admin  dashboard...")
    @Test(priority = 7)
    public void upcomingHolidayCardExist() {
        Assert.assertTrue(adminHomePage.isUpcomingHolidayCardExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing upcoming holiday card view all button available or not in admin  dashboard...")
    @Test(priority = 8)
    public void upcomingHolidayCardViewAllButtonExist() {
        Assert.assertTrue(adminHomePage.isUpcomingHolidayCardViewAllButtonExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing notifications card available or not in admin  dashboard...")
    @Test(priority = 9)
    public void notificationsCardExist() {
        Assert.assertTrue(adminHomePage.isNotificationsCardExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing notifications card view all button available or not in admin  dashboard...")
    @Test(priority = 10)
    public void notificationsCardViewAllButtonExist() {
        Assert.assertTrue(adminHomePage.isNotificationsCardViewAllButtonExist());
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the total employee card, is it navigating to employee page or not  in admin  dashboard...")
    @Test(priority = 11 )
    public void totalEmployeesCountCardIsNavigating() {
        adminEmployeePage = adminHomePage.clickOnTotalEmployeesCountCard();
        String actualURL = adminEmployeePage.getAdminEmployeePageUrl();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_EMPLOYEE_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on Leave card, is it navigating to Leaves History page or not  in admin  dashboard...")
    @Test(priority = 12 )
    public void onLeavesCountCardIsNavigating() {
        adminLeavesHistoryPage = adminHomePage.clickOnLeaveCountCard();
        String actualURL = adminLeavesHistoryPage.getAdminLeavesHistoryPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_LEAVES_HISTORY_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on total clients card, is it navigating to client management page or not  in admin  dashboard...")
    @Test(priority = 13 )
    public void totalClientsCountCardIsNavigating() {
        adminClientManagementPage = adminHomePage.clickOnTotalClientsCard();
        String actualURL = adminClientManagementPage.getAdminClientManagementPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_CLIENT_MANAGEMENT_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking the on work from home card, is it navigating to work from home History page or not  in admin  dashboard...")
    @Test(priority = 14 )
    public void workFromHomeCountCardIsNavigating() {
        adminWorkFromHomeHistoryPage = adminHomePage.clickOnWorkFromHomeCountCard();
        String actualURL = adminWorkFromHomeHistoryPage.getAdminWorkFromHomeHistoryPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_WORK_FROM_HOME_HISTORY_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking upcoming holiday card view all button,is it navigating to public holidays page or not...")
    @Test(priority = 15)
    public void upcomingHolidayCardViewAllNavigating() {
        adminPublicHolidaysPage = adminHomePage.clickOnUpcomingHolidayViewAllButton();
        String actualURL = adminPublicHolidaysPage.getAdminPublicHolidaysPageURL();
        Assert.assertTrue(actualURL.contains(AppConstants.ADMIN_PUBLIC_HOLIDAYS_PAGE_URL_FRACTION_VALUE));
    }

    @Severity(SeverityLevel.NORMAL)
    @Description("...testing after clicking notifications card view all button,is it navigating to notifications page or not...")
    @Test(priority = 16 )
    public void notificationsCardViewAllNavigating() {
        adminNotificationsPage = adminHomePage.clickOnNotificationsViewAllButton();
        Assert.assertTrue(adminNotificationsPage.checkAdminNotificationsPageURL());
    }
    
}
