package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.PnbPlanpage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

public class AuditPlanAutharization extends PnbPlanpage{
	
	@Test(priority=0)
	public void SaveAuditPlanAutharizationScreen() throws IOException, InterruptedException {
		test = extent.createTest("PNB Audit Plan Screen");
		test.createNode("Audit Plan Authorization Screen Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username1);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully logged into PNB portal");
		}		
		PnbPlanpage AuditplanScreen = PageFactory.initElements(driver, PnbPlanpage.class);
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Quickaccessmenu()));
		action.moveToElement(AuditplanScreen.Quickaccessmenu()).click().build().perform();
		Thread.sleep(2000);
		action.moveToElement(AuditplanScreen.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.AuditButtonclick()));
		action.moveToElement(AuditplanScreen.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Auditplanschedule()));
		action.moveToElement(AuditplanScreen.Auditplanschedule()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.AuditPlanAutharization()));
		action.moveToElement(AuditplanScreen.AuditPlanAutharization()).click().build().perform();
		WebElement circleDropDownselect = AuditplanScreen.CircleDropDown();
		Select S = new Select(circleDropDownselect);
		S.selectByVisibleText("001-CHENNAI");
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.BranchSelection()));
		action.moveToElement(AuditplanScreen.BranchSelection()).click().build().perform();
		TakeSnap("Audit Plan Authorization");
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.AuditplanSaveButton()));
		action.moveToElement(AuditplanScreen.AuditplanSaveButton()).click().build().perform();
		driver.quit();
	}
}
