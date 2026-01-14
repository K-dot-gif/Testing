package org.pnb.testcases;

import java.io.IOException;
import java.util.List;

import org.PNB.ConstantClass;
import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pnbpages.DataSheetPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class KVBTest extends DataSheetPage {

	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveDataSheet() throws InterruptedException, IOException {
		test = extent.createTest("PNB Audit Observation Screen");
		test.createNode("Audit Add Account Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(2000);
		loginpage.setUserName(ConstantClass.Auditoruser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		DataSheetPage framework = PageFactory.initElements(iframe, DataSheetPage.class);
		DataSheetPage Data = PageFactory.initElements(driver, DataSheetPage.class);
		Thread.sleep(2000);
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		w.until(ExpectedConditions.visibilityOf(Data.Moduleselectionscreen()));
		action.moveToElement(Data.Moduleselectionscreen()).click().build().perform();
		Thread.sleep(2000);
		for (int i = 1; i <= 3; i++) {
			String auditeeCode = Data1.getCellData(0, 6, i).trim();
			// Construct a dynamic XPath to match <a> tags that start with the AuditeeCode
			String xpath = "//a[starts-with(normalize-space(text()), '" + auditeeCode + "-')]";
			w.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
			// Get all matching <a> tags
			List<WebElement> auditeeLinks = driver.findElements(By.xpath(xpath));
			if (auditeeLinks.size() > 0) {
				WebElement desiredLink = auditeeLinks.get(0);
				// or loop if you want to click a specific one
				w.until(ExpectedConditions.elementToBeClickable(desiredLink));
				desiredLink.click();
				System.out.println("Clicked: " + desiredLink.getText());
				Thread.sleep(2000);
				w.until(ExpectedConditions.visibilityOf(Data.AuditButtonclick()));
				action.moveToElement(Data.AuditButtonclick()).click().build().perform();
				w.until(ExpectedConditions.visibilityOf(Data.DatasheetClick()));
				action.moveToElement(Data.DatasheetClick()).click().build().perform();
				w.until(ExpectedConditions.visibilityOf(Data.ReviewDatasheets()));
				action.moveToElement(Data.ReviewDatasheets()).click().build().perform();

				Thread.sleep(2000);
				w.until(ExpectedConditions.visibilityOf(Data.Homeclick()));
				action.moveToElement(Data.Homeclick()).click().build().perform();

				Thread.sleep(2000);
				w.until(ExpectedConditions.visibilityOf(Data.Showauditee()));
				action.moveToElement(Data.Showauditee()).click().build().perform();
			} else {
				System.out.println("No Auditee found with code: " + auditeeCode);

			}

		}
	}
}
