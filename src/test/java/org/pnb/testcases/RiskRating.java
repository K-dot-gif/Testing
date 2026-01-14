package org.pnb.testcases;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.PNB.ConstantClass;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.ObservationAuthorizationPage;
import org.pnbpages.Pnbloginpage;
import org.pnbpages.RiskRatingPage;
import org.testng.annotations.Test;

import net.bytebuddy.agent.builder.AgentBuilder.RedefinitionStrategy.DiscoveryStrategy.Explicit;

public class RiskRating extends RiskRatingPage {
	
	@Test(priority = 0)
	private void SaveObservationauthorization() throws InterruptedException, IOException {
		test = extent.createTest("PNB Risk Rating Screen");
		test.createNode("Audit Risk Rating Positive Flow");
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
		RiskRatingPage Risk = PageFactory.initElements(driver, RiskRatingPage.class);
		ObservationAuthorizationPage Authorization = PageFactory.initElements(driver, ObservationAuthorizationPage.class);
		w.until(ExpectedConditions.visibilityOf(Risk.Moduleselectionscreen()));
		action.moveToElement(Risk.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Authorization.AuditeeSelect()));
		action.moveToElement(Authorization.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Risk.AuditButtonclick()));
		action.moveToElement(Risk.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Risk.Ratingmenu()));
		action.moveToElement(Risk.Ratingmenu()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Risk.Riskratingprocees()));
		action.moveToElement(Risk.Riskratingprocees()).click().build().perform();
		w.until(ExpectedConditions.alertIsPresent()).accept();
		TakeSnap("Business risk screen");
		Thread.sleep(3000);
		w.until(ExpectedConditions.visibilityOf(Risk.Businessrisksave()));
		action.moveToElement(Risk.Businessrisksave()).click().build().perform();
		TakeSnap("Control risk screen");
		w.until(ExpectedConditions.visibilityOf(Risk.Controlrisksave()));
		action.moveToElement(Risk.Controlrisksave()).click().build().perform();
		Thread.sleep(3000);
		TakeSnap("Risk Matrix screen");
		w.until(ExpectedConditions.visibilityOf(Risk.Riskmatrixsave()));
		action.moveToElement(Risk.Riskmatrixsave()).click().build().perform();
		Thread.sleep(3000);
		driver.quit();
	}
}
