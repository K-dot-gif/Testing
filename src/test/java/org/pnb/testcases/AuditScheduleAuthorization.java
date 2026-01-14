package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.PnbPlanpage;
import org.pnbpages.Pnbloginpage;
import org.pnbpages.ScheduleScreenpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class AuditScheduleAuthorization extends ScheduleScreenpage {

	@Test(priority = 0)
	private void SaveAuditScheduleAuthorizationScreen() throws IOException, InterruptedException {
		ReadFromExcel AuditScheduleExcel1 = new ReadFromExcel(
				"C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
		test = extent.createTest("PNB Audit Schedule Authorization Screen");
		test.createNode("Audit Schedule Authorization Screen Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully logged into PNB portal");
		}
		ScheduleScreenpage AuditScheduleAuthorization = PageFactory.initElements(driver, ScheduleScreenpage.class);
		PnbPlanpage AuditplanScreen = PageFactory.initElements(driver, PnbPlanpage.class);
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Quickaccessmenu()));
		action.moveToElement(AuditplanScreen.Quickaccessmenu()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Moduleselectionscreen()));
		action.moveToElement(AuditScheduleAuthorization.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.AuditButtonclick()));
		action.moveToElement(AuditScheduleAuthorization.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.Auditplanschedule()));
		action.moveToElement(AuditScheduleAuthorization.Auditplanschedule()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.AuditScheduleAuthorizationClick()));
		action.moveToElement(AuditScheduleAuthorization.AuditScheduleAuthorizationClick()).click().build().perform();
		WebElement circleDropDownselect = AuditScheduleAuthorization.Auditschedulecircledropdown();
		Select S = new Select(circleDropDownselect);
		S.selectByValue("001");
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.AuditeeCodeAndNameSearch()));
		AuditScheduleAuthorization.AuditeeCodeAndNameSearch().sendKeys(AuditScheduleExcel1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.SelectAuditee()));
		action.moveToElement(AuditScheduleAuthorization.SelectAuditee()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.SelectingBranchScheduleAuthorization()));
		action.moveToElement(AuditScheduleAuthorization.SelectingBranchScheduleAuthorization()).click().build().perform();
		TakeSnap("Audit Schedule Screen");
		w.until(ExpectedConditions.visibilityOf(AuditScheduleAuthorization.ScheduleSaveButtonClick()));
		action.moveToElement(AuditScheduleAuthorization.ScheduleSaveButtonClick()).click().build().perform();
		driver.quit();
	}

}
