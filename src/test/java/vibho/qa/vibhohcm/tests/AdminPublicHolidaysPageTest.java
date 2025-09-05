package vibho.qa.vibhohcm.tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import vibho.qa.vibhohcm.base.BaseTest;

public class AdminPublicHolidaysPageTest extends BaseTest {

	private String holidayName= testUtil.generateRandomText(5)+"_Holiday";
	private String holidayDate="1-Jan-2024";//TestUtil.generateRandomNextCalendarDate();//"1-Jan-2024";
	LocalDate date = LocalDate.now(); 
	private String endDate=date.format(DateTimeFormatter.ofPattern("d-MMM-yyyy"));//"31-Jul-2024";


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
			adminPublicHolidaysPage.clickSaveButton();
			
			adminPublicHolidaysPage.enterPublicHolidayname(holidayName);
			adminPublicHolidaysPage.selectHolidayDate(endDate);
			//adminPublicHolidaysPage.selectHolidayDate(testUtil.generateRandomNextCalendarDate());
			adminPublicHolidaysPage.clickSaveButton();
			if(adminPublicHolidaysPage.isSuccessMessageDisplayedAddingHoliday()) {
				Assert.assertTrue(adminPublicHolidaysPage.isSuccessMessageDisplayedAddingHoliday());
				adminPublicHolidaysPage.clickOkButton();
				break;
			}
			else {
				adminPublicHolidaysPage.clickOkButton();
			}
		}
	}
	@Test(priority = 2)
	public void updatePublicHoliday() throws InterruptedException {
		adminPublicHolidaysPage.clickOnSearch(holidayName);
		adminPublicHolidaysPage.clickOnDropDown();
		adminPublicHolidaysPage.clickOnEdit();
		adminPublicHolidaysPage.enterPublicHolidayname("new"+holidayName);
		adminPublicHolidaysPage.clickOnUpdate();
		Assert.assertTrue(adminPublicHolidaysPage.isSuccessMessageDisplayedUpdateHoliday());
		adminPublicHolidaysPage.clickOkButton();
	}
	@Test(priority = 3)
	public void inActivePublicHoliday() throws InterruptedException {
		adminPublicHolidaysPage.clickOnSearch("new"+holidayName);
		adminPublicHolidaysPage.clickOnActive();
		adminPublicHolidaysPage.clickOnYesForStatusChanged();
		Assert.assertTrue(adminPublicHolidaysPage.isSuccessMessageDisplayedStatusUpdateHoliday());
		adminPublicHolidaysPage.clickOkButton();
	}

}

