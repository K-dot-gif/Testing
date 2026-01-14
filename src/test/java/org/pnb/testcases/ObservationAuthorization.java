package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.ObservationAuthorizationPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

public class ObservationAuthorization extends ObservationAuthorizationPage{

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
		ObservationAuthorizationPage Authorization = PageFactory.initElements(driver, ObservationAuthorizationPage.class);
		w.until(ExpectedConditions.visibilityOf(Authorization.Moduleselectionscreen()));
		action.moveToElement(Authorization.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Authorization.AuditeeSelect()));
		action.moveToElement(Authorization.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.AuditButtonclick()));
		action.moveToElement(Authorization.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.Auditexecution()));
		action.moveToElement(Authorization.Auditexecution()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.ObservationAuthorization()));
		action.moveToElement(Authorization.ObservationAuthorization()).click().build().perform();
		WebElement Filter = w.until(ExpectedConditions.visibilityOf(Authorization.Filtertype()));
		Select F=new Select(Filter);
		F.selectByVisibleText("Area");
		w.until(ExpectedConditions.visibilityOf(Authorization.Areawiseselectallbutton()));
		action.moveToElement(Authorization.Areawiseselectallbutton()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.AuthorizationProceedbutton()));
		action.moveToElement(Authorization.AuthorizationProceedbutton()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Authorization.AuthorizationSelectAllbutton()));
		action.moveToElement(Authorization.AuthorizationSelectAllbutton()).click().build().perform();
		TakeSnap("Observation Authorization Screen");
		w.until(ExpectedConditions.visibilityOf(Authorization.AuthorizationSaveallbutton()));
		action.moveToElement(Authorization.AuthorizationSaveallbutton()).click().build().perform();
		driver.quit();
}
}
