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

public class AuditSchedule extends PnbPlanpage {

	ReadFromExcel AuditScheduleExcel1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	public void SaveTheAuditScheduleScreen() throws IOException, InterruptedException {
		test = extent.createTest("PNB Audit Schedule Screen");
		test.createNode("Audit Schedule Screen Positive Flow");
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
		ScheduleScreenpage AuditSchedule = PageFactory.initElements(driver, ScheduleScreenpage.class);
		PnbPlanpage AuditplanScreen = PageFactory.initElements(driver, PnbPlanpage.class);
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Quickaccessmenu()));
		action.moveToElement(AuditplanScreen.Quickaccessmenu()).click().build().perform();
		Thread.sleep(2000);
		action.moveToElement(AuditSchedule.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.AuditButtonclick()));
		action.moveToElement(AuditSchedule.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Auditplanschedule()));
		action.moveToElement(AuditSchedule.Auditplanschedule()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Auditscheduleclick()));
		action.moveToElement(AuditSchedule.Auditscheduleclick()).click().build().perform();
		WebElement circleDropDownselect = AuditSchedule.Auditschedulecircledropdown();
		Select S = new Select(circleDropDownselect);
		S.selectByValue("001");
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.GenerateButtonClick()));
		action.moveToElement(AuditSchedule.GenerateButtonClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.AuditeeCodeAndNameSearch()));
		AuditSchedule.AuditeeCodeAndNameSearch().sendKeys(AuditScheduleExcel1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.SelectAuditee()));
		action.moveToElement(AuditSchedule.SelectAuditee()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.SelectingBranch()));
		action.moveToElement(AuditSchedule.SelectingBranch()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Auditteamleadclick()));
		action.moveToElement(AuditSchedule.Auditteamleadclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Auditteamleaderselect()));
		action.moveToElement(AuditSchedule.Auditteamleaderselect()).click().build().perform();
		Thread.sleep(3000);
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.AuditteamMemberClick()));
		action.moveToElement(AuditSchedule.AuditteamMemberClick()).click().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Teammemberselect()));
		action.moveToElement(AuditSchedule.Teammemberselect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Teammemberaddbuttonclick()));
		action.moveToElement(AuditSchedule.Teammemberaddbuttonclick()).click().build().perform();
		Thread.sleep(3000);
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.Fromdate()));
		action.moveToElement(AuditSchedule.Fromdate()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.FromDateSelect()));
		action.moveToElement(AuditSchedule.FromDateSelect()).click().build().perform();
		TakeSnap("Audit Schedule");
		w.until(ExpectedConditions.visibilityOf(AuditSchedule.ScheduleSaveButtonClick()));
		action.moveToElement(AuditSchedule.ScheduleSaveButtonClick()).click().build().perform();
		driver.quit();
	}
}
