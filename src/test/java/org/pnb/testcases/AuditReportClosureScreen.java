package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.BranchCompliancePage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class AuditReportClosureScreen extends BranchCompliancePage {

	ReadFromExcel Reportclosure = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveRecommendationmakerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Branch Compliance Checker Positive Flow");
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
		BranchCompliancePage Closure = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Closure.Moduleselectionscreen()));
		action.moveToElement(Closure.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Closure.AuditeeSelect()));
		action.moveToElement(Closure.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.AuditButtonclick()));
		action.moveToElement(Closure.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.RecommendationClick()));
		action.moveToElement(Closure.RecommendationClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.RecommendationMaker()));
		action.moveToElement(Closure.RecommendationMaker()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakerremarks()));
		Closure.Recommendationmakerremarks().sendKeys(Reportclosure.getCellData(6, 4, 1));
		TakeSnap("Recommendation maker screen");
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakersavebutton()));
		action.moveToElement(Closure.Recommendationmakersavebutton()).click().build().perform();
		driver.quit();
	}

	@Test(priority = 1)
	private void SaveRecommendationCheckerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Branch Compliance Checker Positive Flow");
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
		BranchCompliancePage Closure = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Closure.Moduleselectionscreen()));
		action.moveToElement(Closure.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Closure.AuditeeSelect()));
		action.moveToElement(Closure.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.AuditButtonclick()));
		action.moveToElement(Closure.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.RecommendationClick()));
		action.moveToElement(Closure.RecommendationClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.RecommendationChecker()));
		action.moveToElement(Closure.RecommendationChecker()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakerremarks()));
		Closure.Recommendationmakerremarks().sendKeys(Reportclosure.getCellData(6, 5, 1));
		TakeSnap("Recommendation checker screen");
		w.until(ExpectedConditions.visibilityOf(Closure.RecommendationcheckerAccept()));
		action.moveToElement(Closure.RecommendationcheckerAccept()).click().build().perform();
		driver.quit();
	}

	@Test(priority = 2)
	private void SaveReportClosuremakerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Branch Compliance Checker Positive Flow");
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
		w.until(ExpectedConditions.visibilityOf(Closure.Moduleselectionscreen()));
		action.moveToElement(Closure.Moduleselectionscreen()).click().build().perform();
		WebElement ZAO = w.until(ExpectedConditions.visibilityOf(Closure.ZAOdropdown()));
		Select ZAO1 = new Select(ZAO);
		ZAO1.selectByVisibleText("446900-ZAO - CHENNAI");
		WebElement Circle = w.until(ExpectedConditions.visibilityOf(Closure.Circledropdown()));
		Select Circle1 = new Select(Circle);
		Circle1.selectByVisibleText("377800-CIRCLE OFFICE CHENNAI - SOUTH");
		w.until(ExpectedConditions.visibilityOf(Closure.Branchsearch()));
		Closure.Branchsearch().sendKeys(Data1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(Closure.AuditeeSelect()));
		action.moveToElement(Closure.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Closure.AuditButtonclick()));
		action.moveToElement(Closure.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.ReportClosure()));
		action.moveToElement(Closure.ReportClosure()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.ReportClosureMaker()));
		action.moveToElement(Closure.ReportClosureMaker()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakerremarks()));
		Closure.Recommendationmakerremarks().sendKeys(Reportclosure.getCellData(6, 6, 1));
		TakeSnap("Report closure maker screen");
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakersavebutton()));
		action.moveToElement(Closure.Recommendationmakersavebutton()).click().build().perform();
		driver.quit();
	}

	@Test(priority = 3)
	private void SaveReportClosureCheckerScreen() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Report closure checker Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username1);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		BranchCompliancePage Closure = PageFactory.initElements(driver, BranchCompliancePage.class);
		w.until(ExpectedConditions.visibilityOf(Closure.Moduleselectionscreen()));
		action.moveToElement(Closure.Moduleselectionscreen()).click().build().perform();
		WebElement ZAO = w.until(ExpectedConditions.visibilityOf(Closure.ZAOdropdown()));
		Select ZAO1 = new Select(ZAO);
		ZAO1.selectByVisibleText("446900-ZAO - CHENNAI");
		WebElement Circle = w.until(ExpectedConditions.visibilityOf(Closure.Circledropdown()));
		Select Circle1 = new Select(Circle);
		Circle1.selectByVisibleText("377800-CIRCLE OFFICE CHENNAI - SOUTH");
		w.until(ExpectedConditions.visibilityOf(Closure.Branchsearch()));
		Closure.Branchsearch().sendKeys(Data1.getCellData(0, 6, 1));
		w.until(ExpectedConditions.visibilityOf(Closure.AuditeeSelect()));
		action.moveToElement(Closure.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Closure.AuditButtonclick()));
		action.moveToElement(Closure.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.ReportClosure()));
		action.moveToElement(Closure.ReportClosure()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.ReportClosureChecker()));
		action.moveToElement(Closure.ReportClosureChecker()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Closure.Recommendationmakerremarks()));
		Closure.Recommendationmakerremarks().sendKeys(Reportclosure.getCellData(6, 7, 1));
		TakeSnap("Report closure checker screen");
		w.until(ExpectedConditions.visibilityOf(Closure.ReportclosurecheckerSavebutton()));
		action.moveToElement(Closure.ReportclosurecheckerSavebutton()).click().build().perform();
		driver.quit();
	}
}
