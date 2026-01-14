package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.ObservationAuthorizationPage;
import org.pnbpages.Pnbloginpage;
import org.pnbpages.ReportReleasepage;
import org.testng.annotations.Test;

public class ReportRelease extends ReportReleasepage {

	@Test(priority = 0)
	private void SaveObservationauthorization() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Audit Add Account Positive Flow");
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
		ReportReleasepage release = PageFactory.initElements(driver, ReportReleasepage.class);
		ObservationAuthorizationPage Authorization = PageFactory.initElements(driver, ObservationAuthorizationPage.class);
		w.until(ExpectedConditions.visibilityOf(release.Moduleselectionscreen()));
		action.moveToElement(release.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.AuditeeSelect()));
		action.moveToElement(Authorization.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(release.AuditButtonclick()));
		action.moveToElement(release.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(release.Reportrelease()));
		action.moveToElement(release.Reportrelease()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(release.Reportrelease1()));
		action.moveToElement(release.Reportrelease1()).click().build().perform();
		TakeSnap("Report Release Screen shot");
		action.moveToElement(release.Reportreleasesave()).click().build().perform();
		w.until(ExpectedConditions.alertIsPresent()).accept();
		driver.quit();
	}
}
