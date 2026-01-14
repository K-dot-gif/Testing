package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.ExitMeetingPage;
import org.pnbpages.Pnbloginpage;
import org.pnbpages.WrapupPage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class ExitMeeting extends ExitMeetingPage {

	ReadFromExcel Exit1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveExitMeeting() throws InterruptedException, IOException {
		test = extent.createTest("PNB Exit meeting screen");
		test.createNode("Exit meeting positive flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.Branchuser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		ExitMeetingPage Exit = PageFactory.initElements(driver, ExitMeetingPage.class);
		w.until(ExpectedConditions.visibilityOf(Exit.Moduleselectionscreen()));
		action.moveToElement(Exit.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Exit.AuditButtonclick()));
		action.moveToElement(Exit.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Exit.AuditExecution()));
		action.moveToElement(Exit.AuditExecution()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Exit.Exitmeetingclick()));
		action.moveToElement(Exit.Exitmeetingclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Exit.Exitmeetingtextfield()));
		Exit.Exitmeetingtextfield().sendKeys(Exit1.getCellData(5, 1, 1));
		TakeSnap("Exit meeting screen");
		w.until(ExpectedConditions.visibilityOf(Exit.Exitmeetingsave()));
		action.moveToElement(Exit.Exitmeetingsave()).click().build().perform();
		driver.quit();
	}

	@Test(priority = 1)
	private void SaveAuditMandaysUpdation() throws InterruptedException, IOException {
		test = extent.createTest("PNB Audit mandays screen");
		test.createNode("Audit mandays positive flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.Auditoruser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		ExitMeetingPage Audit = PageFactory.initElements(driver, ExitMeetingPage.class);
		w.until(ExpectedConditions.visibilityOf(Audit.Moduleselectionscreen()));
		action.moveToElement(Audit.Moduleselectionscreen()).click().build().perform();
		WrapupPage Wrap = PageFactory.initElements(driver, WrapupPage.class);
		w.until(ExpectedConditions.visibilityOf(Wrap.Auditeesearch()));
		Wrap.Auditeesearch().sendKeys(Data1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(Audit.AuditeeSelect()));
		action.moveToElement(Audit.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Audit.AuditButtonclick()));
		action.moveToElement(Audit.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Audit.Riskclick()));
		action.moveToElement(Audit.Riskclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Audit.Mandayssave()));
		action.moveToElement(Audit.Mandayssave()).click().build().perform();
		TakeSnap("Audit mandays screen");
		w.until(ExpectedConditions.visibilityOf(Audit.Auditmandayssavebuttonclick()));
		action.moveToElement(Audit.Auditmandayssavebuttonclick()).click().build().perform();
		driver.quit();
	}
}
