package org.pnb.testcases;

import java.io.IOException;

import javax.swing.text.AbstractDocument.BranchElement;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.AuditResultDetailPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import ReadFromExcel.ReadFromExcel;

public class AuditResultDetails extends AuditResultDetailPage  {
	
	ReadFromExcel AuditScheduleExcel1 = new ReadFromExcel(
			"C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	@Test(priority=0)
	private void SaveAuditResultDetailscreen() throws IOException, InterruptedException {
		test = extent.createTest("PNB Audit Schedule Authorization Screen");
		test.createNode("Audit Result details Screen Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.ResultDetailUser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully logged into PNB portal");
		}
		AuditResultDetailPage ResultDetails = PageFactory.initElements(driver, AuditResultDetailPage.class);
		w.until(ExpectedConditions.visibilityOf(ResultDetails.Moduleselectionscreen()));
		action.moveToElement(ResultDetails.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(ResultDetails.AuditButtonclick()));
		action.moveToElement(ResultDetails.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.GeneralButtonClick()));
		action.moveToElement(ResultDetails.GeneralButtonClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.Auditresultdetailsclick()));
		action.moveToElement(ResultDetails.Auditresultdetailsclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.AuditResultDetailsSearchField()));
		ResultDetails.AuditResultDetailsSearchField().sendKeys(AuditScheduleExcel1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(ResultDetails.ResultDetailBranchSelection()));
		Thread.sleep(3000);
		action.moveToElement(ResultDetails.ResultDetailBranchSelection()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.ResultdetailDatePicker()));
		action.moveToElement(ResultDetails.ResultdetailDatePicker()).click().build().perform();
		WebElement YearMonth = w.until(ExpectedConditions.visibilityOf(ResultDetails.ResultDetailsMonthDateSelect()));
		Select Y = new Select(YearMonth);
		Y.selectByVisibleText("2021");
		w.until(ExpectedConditions.visibilityOf(ResultDetails.DateSelect()));
		action.moveToElement(ResultDetails.DateSelect()).click().build().perform();
		WebElement Riskdrop = w.until(ExpectedConditions.visibilityOf(ResultDetails.RiskDropDownSelect()));
		Select R=new Select(Riskdrop);
		R.selectByVisibleText("Medium");
		WebElement Trendrisk = w.until(ExpectedConditions.visibilityOf(ResultDetails.RiskTrend()));
		Select TR = new Select(Trendrisk);
		TR.selectByVisibleText("Decrease");
		w.until(ExpectedConditions.visibilityOf(ResultDetails.DueDateSelect()));
		action.moveToElement(ResultDetails.DueDateSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.NextDateSelect()));
		action.moveToElement(ResultDetails.NextDateSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.AuditorNameSelect())).clear();
		ResultDetails.AuditorNameSelect().sendKeys(AuditScheduleExcel1.getCellData(1, 1, 1));
		w.until(ExpectedConditions.visibilityOf(ResultDetails.CheckBoxSelect()));
		action.moveToElement(ResultDetails.CheckBoxSelect()).click().build().perform();
		TakeSnap("Audit result Details");
		w.until(ExpectedConditions.visibilityOf(ResultDetails.ResultDetailsSaveButton()));
		action.moveToElement(ResultDetails.ResultDetailsSaveButton()).click().build().perform();
		test.pass("Audit Result Details Saved Successfully For The Branch");
		driver.quit();
	}
}
