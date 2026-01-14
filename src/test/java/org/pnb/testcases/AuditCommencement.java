package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.AuditCommencementPage;
import org.pnbpages.PnbPlanpage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class AuditCommencement extends AuditCommencementPage {

	ReadFromExcel AuditCommencementExcel = new ReadFromExcel(
			"C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	public void SaveAuditCommencementScreen() throws IOException, InterruptedException {

		test = extent.createTest("PNB Audit Commencement Screen");
		test.createNode("Audit Commencement Positive Flow");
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
		AuditCommencementPage AuditCommence = PageFactory.initElements(driver, AuditCommencementPage.class);
		PnbPlanpage AuditplanScreen = PageFactory.initElements(driver, PnbPlanpage.class);
		w.until(ExpectedConditions.visibilityOf(AuditCommence.Moduleselectionscreen()));
		action.moveToElement(AuditCommence.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditCommence.CommencementSearch()));
		AuditCommence.CommencementSearch().sendKeys(AuditCommencementExcel.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(AuditCommence.AuditeeSelect()));
		action.moveToElement(AuditCommence.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(AuditCommence.AuditButtonclick()));
		action.moveToElement(AuditCommence.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditCommence.AuditExecutionClick()));
		action.moveToElement(AuditCommence.AuditExecutionClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditCommence.AuditCommencementClick()));
		action.moveToElement(AuditCommence.AuditCommencementClick()).click().build().perform();
		Thread.sleep(3000);
		w.until(ExpectedConditions.visibilityOf(AuditCommence.AuditCommenceSaveButton()));
		action.moveToElement(AuditCommence.AuditCommenceSaveButton()).click().build().perform();
		Thread.sleep(5000);
		driver.quit();
	}
}
