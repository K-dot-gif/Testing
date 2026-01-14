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

public class Wrapup extends WrapupPage {
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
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
		WrapupPage Wrap = PageFactory.initElements(driver, WrapupPage.class);
		w.until(ExpectedConditions.visibilityOf(Wrap.Moduleselectionscreen()));
		action.moveToElement(Wrap.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Wrap.Auditeesearch()));
		Wrap.Auditeesearch().sendKeys(Data1.getCellData(0, 6, 1));
		
		w.until(ExpectedConditions.visibilityOf(Wrap.AuditeeSelect()));
		action.moveToElement(Wrap.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Wrap.AuditButtonclick()));
		action.moveToElement(Wrap.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Wrap.Auditexecution()));
		action.moveToElement(Wrap.Auditexecution()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Wrap.AuditWrapup()));
		action.moveToElement(Wrap.AuditWrapup()).click().build().perform();
		TakeSnap("Audit wrapup screen");
		w.until(ExpectedConditions.visibilityOf(Wrap.Wrapupsavebutton()));
		action.moveToElement(Wrap.Wrapupsavebutton()).click().build().perform();
		driver.quit();
	}
}
