package org.pnb.testcases;

import java.io.IOException;
import java.util.List;

import org.PNB.ConstantClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.BranchCompliancePage;
import org.pnbpages.DataSheetPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class ComplianceFlowTesting extends BranchCompliancePage {

	ReadFromExcel branch1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveBranchComplianceMakerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Branch Compliance Maker Positive Flow");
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
		BranchCompliancePage Branch = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Branch.Moduleselectionscreen()));
		action.moveToElement(Branch.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.AuditButtonclick()));
		action.moveToElement(Branch.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliacneCklisk()));
		action.moveToElement(Branch.BranchcompliacneCklisk()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.BranchMaker()));
		action.moveToElement(Branch.BranchMaker()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Branchselectalloption()));
		action.moveToElement(Branch.Branchselectalloption()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancetextarea1()));
		Branch.Compliancetextarea1().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist2()));
		Branch.Compliancechecklist2().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist3()));
		Branch.Compliancechecklist3().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist4()));
		Branch.Compliancechecklist4().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist5()));
		Branch.Compliancechecklist5().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist6()));
		Branch.Compliancechecklist6().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist7()));
		Branch.Compliancechecklist7().sendKeys(branch1.getCellData(6, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist8()));
		Branch.Compliancechecklist8().sendKeys(branch1.getCellData(6, 0, 1));
		TakeSnap("Branch Maker");
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliancemakerSave()));
		action.moveToElement(Branch.BranchcompliancemakerSave()).click().build().perform();
		Thread.sleep(3000);
		driver.quit();
	}

	@Test(priority = 1)
	private void SaveBranchComplianceCheckerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Branch Compliance Checker Positive Flow");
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
		BranchCompliancePage Branch = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Branch.Moduleselectionscreen()));
		action.moveToElement(Branch.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.AuditButtonclick()));
		action.moveToElement(Branch.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliacneCklisk()));
		action.moveToElement(Branch.BranchcompliacneCklisk()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.BranchChecker()));
		action.moveToElement(Branch.BranchChecker()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Branchselectalloption()));
		action.moveToElement(Branch.Branchselectalloption()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancetextarea1()));
		Branch.Compliancetextarea1().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist2()));
		Branch.Compliancechecklist2().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist3()));
		Branch.Compliancechecklist3().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist4()));
		Branch.Compliancechecklist4().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist5()));
		Branch.Compliancechecklist5().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist6()));
		Branch.Compliancechecklist6().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist7()));
		Branch.Compliancechecklist7().sendKeys(branch1.getCellData(6, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist8()));
		Branch.Compliancechecklist8().sendKeys(branch1.getCellData(6, 1, 1));
		TakeSnap("Branch Checker");
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliancemakerSave()));
		action.moveToElement(Branch.BranchcompliancemakerSave()).click().build().perform();
		Thread.sleep(3000);
		driver.quit();
	}

	@Test(priority = 2)
	private void SaveZAOComplianceMakerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("ZAO Compliance Maker Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.ZAOuser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		BranchCompliancePage Branch = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Branch.Moduleselectionscreen()));
		action.moveToElement(Branch.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.AuditeeSelect()));
		action.moveToElement(Branch.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.AuditButtonclick()));
		action.moveToElement(Branch.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliacneCklisk()));
		action.moveToElement(Branch.BranchcompliacneCklisk()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.ZAOMaker()));
		action.moveToElement(Branch.ZAOMaker()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Branchselectalloption()));
		action.moveToElement(Branch.Branchselectalloption()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancetextarea1()));
		Branch.Compliancetextarea1().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist2()));
		Branch.Compliancechecklist2().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist3()));
		Branch.Compliancechecklist3().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist4()));
		Branch.Compliancechecklist4().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist5()));
		Branch.Compliancechecklist5().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist6()));
		Branch.Compliancechecklist6().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist7()));
		Branch.Compliancechecklist7().sendKeys(branch1.getCellData(6, 2, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist8()));
		Branch.Compliancechecklist8().sendKeys(branch1.getCellData(6, 2, 1));
		TakeSnap("ZAO maker compliance screen");
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliancemakerSave()));
		action.moveToElement(Branch.BranchcompliancemakerSave()).click().build().perform();
		Thread.sleep(3000);
		driver.quit();
	}

	@Test(priority = 3)
	private void SaveZAOComplianceCheckerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("ZAO Compliance Maker Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.ZAOuser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		BranchCompliancePage Branch = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Branch.Moduleselectionscreen()));
		action.moveToElement(Branch.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.AuditeeSelect()));
		action.moveToElement(Branch.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.AuditButtonclick()));
		action.moveToElement(Branch.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliacneCklisk()));
		action.moveToElement(Branch.BranchcompliacneCklisk()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Branch.ZAOChecker()));
		action.moveToElement(Branch.ZAOChecker()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Branchselectalloption()));
		action.moveToElement(Branch.Branchselectalloption()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancetextarea1()));
		Branch.Compliancetextarea1().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist2()));
		Branch.Compliancechecklist2().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist3()));
		Branch.Compliancechecklist3().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist4()));
		Branch.Compliancechecklist4().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist5()));
		Branch.Compliancechecklist5().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist6()));
		Branch.Compliancechecklist6().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist7()));
		Branch.Compliancechecklist7().sendKeys(branch1.getCellData(6, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Branch.Compliancechecklist8()));
		Branch.Compliancechecklist8().sendKeys(branch1.getCellData(6, 3, 1));
		TakeSnap("ZAO checker compliance screen");
		w.until(ExpectedConditions.visibilityOf(Branch.BranchcompliancemakerSave()));
		action.moveToElement(Branch.BranchcompliancemakerSave()).click().build().perform();
		Thread.sleep(3000);
		driver.quit();

	}
}
