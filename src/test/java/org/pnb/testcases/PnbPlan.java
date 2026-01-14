package org.pnb.testcases;

import java.io.IOException;
import org.PNB.ConstantClass;
import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.PnbPlanpage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

public class PnbPlan extends PnbPlanpage {
	
	@Test(priority=0)
	public void SaveAuditPlanScreen() throws IOException, InterruptedException {
		test = extent.createTest("PNB Audit Plan Screen");
		test.createNode("Audit Plan Screen Positive flow");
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
		PnbPlanpage AuditplanScreen = PageFactory.initElements(driver, PnbPlanpage.class);
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Quickaccessmenu()));
		action.moveToElement(AuditplanScreen.Quickaccessmenu()).click().build().perform();
		Thread.sleep(2000);
		action.moveToElement(AuditplanScreen.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.AuditButtonclick()));
		action.moveToElement(AuditplanScreen.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Auditplanschedule()));
		action.moveToElement(AuditplanScreen.Auditplanschedule()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.Auditplan()));
		action.moveToElement(AuditplanScreen.Auditplan()).click().build().perform();
		WebElement circleDropDownselect = AuditplanScreen.CircleDropDown();
		Select S = new Select(circleDropDownselect);
		S.selectByVisibleText("001-CHENNAI");
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.BranchSelection()));
		action.moveToElement(AuditplanScreen.BranchSelection()).click().build().perform();
		TakeSnap("Audit Plan Screen");
		w.until(ExpectedConditions.visibilityOf(AuditplanScreen.AuditplanSaveButton()));
		action.moveToElement(AuditplanScreen.AuditplanSaveButton()).click().build().perform();
		driver.quit();
	}
}
