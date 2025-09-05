package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class EmployeePublicHolidaysPageTest extends BaseTest {

	String holidayName= testUtil.generateRandomText(5)+"_Holiday";
	LocalDate date = LocalDate.now(); 
	String Date=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));
	//String randomDate=testUtil.generateRandomNextCalendarDate();
    
	@BeforeClass
	public void runThisTest() {
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminPublicHolidaysPage=adminLeavesPage.clickOnPublicHolidaysTab();
	}

	@Test(priority = 1)
	public void addPublicHoliday() throws InterruptedException {
		while(true) {
			adminPublicHolidaysPage.ClickOnAddPublicHoliday();
			//adminPublicHolidaysPage.clickSaveButton();
			System.out.println(holidayName);
			adminPublicHolidaysPage.enterPublicHolidayname(holidayName);
			//adminPublicHolidaysPage.selectHolidayDate(Date);
			
			adminPublicHolidaysPage.selectHolidayDate(testUtil.generateRandomNextCalendarDate());
			adminPublicHolidaysPage.clickSaveButton();
			if(adminPublicHolidaysPage.isSuccessMessageDisplayedAddingHoliday()) {
				Assert.assertTrue(adminPublicHolidaysPage.isSuccessMessageDisplayedAddingHoliday());
				adminPublicHolidaysPage.clickOkButton();
				break;
			}
			else {
				adminPublicHolidaysPage.clickOkButton();
				continue;
			}
		}
		} 
	@Test(priority = 2)
	public void employeePublicHoliday() throws InterruptedException {

		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeePublicHolidaysPage=employeeHomePage.clickOnPublicHolidaysTab();	
		employeePublicHolidaysPage.clickExpandableSearchButton();
		System.out.println(holidayName);
		employeePublicHolidaysPage.enterSearchKeyInSearchBar(holidayName); 
		System.out.println(employeePublicHolidaysPage.getPublicHolidayNameDisplayed(holidayName));
		System.out.println(holidayName);
		Assert.assertEquals(employeePublicHolidaysPage.getPublicHolidayNameDisplayed(holidayName),holidayName); 
	}
	
	@Test(priority = 3)
	public void inActivePublicHoliday() throws InterruptedException {
		employeeHomePage.clickLogoutButton1();
		adminHomePage=loginPage.doLoginAsAdminWithValidCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim());
		adminLeavesPage=adminHomePage.clickOnLeavesTab();
		adminPublicHolidaysPage=adminLeavesPage.clickOnPublicHolidaysTab();
		Thread.sleep(4000); 
		adminPublicHolidaysPage.clickOnSearch(holidayName);
		Thread.sleep(4000); 
		adminPublicHolidaysPage.clickOnActive();
		adminPublicHolidaysPage.clickOnYesForStatusChanged();
		Assert.assertTrue(adminPublicHolidaysPage.isSuccessMessageDisplayedStatusUpdateHoliday());
		adminPublicHolidaysPage.clickOkButton();

		adminHomePage.clickLogoutButton();
		employeeHomePage=loginPage.doLoginAsEmployeeWithValidCredentials(prop.getProperty("employeeId").trim(), prop.getProperty("employeePassword").trim());
		employeePublicHolidaysPage=employeeHomePage.clickOnPublicHolidaysTab();	
		employeePublicHolidaysPage.clickExpandableSearchButton();
		employeePublicHolidaysPage.enterSearchKeyInSearchBar(holidayName); 
		Assert.assertFalse(employeePublicHolidaysPage.isPublicHolidayNameDisplayed1(holidayName));
	}


}
