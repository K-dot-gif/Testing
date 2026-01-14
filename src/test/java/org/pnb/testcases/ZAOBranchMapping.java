package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.AuditResultDetailPage;
import org.pnbpages.BranchCompliancePage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class ZAOBranchMapping extends BranchCompliancePage {
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	@Test(priority = 0)
	public void SaveAddAccountPositiveFlow() throws IOException, InterruptedException {
		test = extent.createTest("PNB Add Account Screen");
		test.createNode("Audit Add Account Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		BranchCompliancePage Closure = PageFactory.initElements(driver, BranchCompliancePage.class);
		AuditResultDetailPage ResultDetails = PageFactory.initElements(driver, AuditResultDetailPage.class);
		w.until(ExpectedConditions.visibilityOf(Closure.Moduleselectionscreen()));
		action.moveToElement(Closure.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.AuditButtonclick()));
		action.moveToElement(Closure.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.GeneralButtonClick()));
		action.moveToElement(ResultDetails.GeneralButtonClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.ZAOMapping()));
		action.moveToElement(ResultDetails.ZAOMapping()).click().build().perform();
		WebElement CZAO = w.until(ExpectedConditions.visibilityOf(ResultDetails.CircleforZAOMap()));
		Select CZ=new Select(CZAO);
		CZ.selectByVisibleText("446900 - ZAO - CHENNAI");
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(ResultDetails.UserClick()));
		action.moveToElement(ResultDetails.UserClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(ResultDetails.Branchsearch()));
		ResultDetails.Branchsearch().sendKeys(Data1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(ResultDetails.Branchselect()));
		action.moveToElement(ResultDetails.Branchselect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(ResultDetails.ZAOmappingSave()));
		action.moveToElement(ResultDetails.ZAOmappingSave()).click().build().perform();
		Thread.sleep(2000);
		driver.quit();
}
}
