package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.Pnbloginpage;
import org.pnbpages.SamplingPage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class Samplingscreen extends SamplingPage {
	
	ReadFromExcel SamplingExcel = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	@Test(priority=0)
	private void SaveAccountSamplingScreen() throws IOException, InterruptedException {
		test = extent.createTest("PNB Add Account Screen");
		test.createNode("Audit Add Account Positive Flow");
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
		SamplingPage Sampling = PageFactory.initElements(driver, SamplingPage.class);
		w.until(ExpectedConditions.visibilityOf(Sampling.Moduleselectionscreen()));
		action.moveToElement(Sampling.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.CommencementSearch()));
		Sampling.CommencementSearch().sendKeys(SamplingExcel.getCellData(2, 0, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Sampling.AuditeeSelect()));
		action.moveToElement(Sampling.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Sampling.AuditButtonclick()));
		action.moveToElement(Sampling.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.Auditexecutionclick()));
		action.moveToElement(Sampling.Auditexecutionclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.AccountSampling()));
		action.moveToElement(Sampling.AccountSampling()).click().build().perform();
		/*w.until(ExpectedConditions.visibilityOf(Sampling.AddMoreAccountClick()));
		action.moveToElement(Sampling.AddMoreAccountClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.Checkboxclick()));
		action.moveToElement(Sampling.Checkboxclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.AccountTransferClick()));
		action.moveToElement(Sampling.AccountTransferClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Sampling.AccountTransferPopupClose()));
		action.moveToElement(Sampling.AccountTransferPopupClose()).click().build().perform();*/
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Sampling.AccountSamplingSaveButton()));
		action.moveToElement(Sampling.AccountSamplingSaveButton()).click().build().perform();
		driver.quit();
	}
}
