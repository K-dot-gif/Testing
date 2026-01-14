package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.DataSheetPage;
import org.pnbpages.DraftRiskRatingPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class DraftRiskRating extends DraftRiskRatingPage {
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveDraftRiskRating() throws InterruptedException, IOException {
		test = extent.createTest("PNB Draft Risk Rating Screen");
		test.createNode("Audit Add Account Positive Flow");
		initialize();
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.Auditoruser);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}
		DraftRiskRatingPage DraftRisk = PageFactory.initElements(driver, DraftRiskRatingPage.class);
		w.until(ExpectedConditions.visibilityOf(DraftRisk.Moduleselectionscreen()));
		action.moveToElement(DraftRisk.Moduleselectionscreen()).click().build().perform();
		DataSheetPage Data = PageFactory.initElements(driver, DataSheetPage.class);
		w.until(ExpectedConditions.visibilityOf(Data.BranchCodePass()));
		Data.BranchCodePass().sendKeys(Data1.getCellData(0, 6, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(DraftRisk.AuditeeSelect()));
		action.moveToElement(DraftRisk.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(DraftRisk.AuditButtonclick()));
		action.moveToElement(DraftRisk.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(DraftRisk.RatingClick()));
		action.moveToElement(DraftRisk.RatingClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftriskclick()));
		action.moveToElement(DraftRisk.Draftriskclick()).click().build().perform();
		//w.until(ExpectedConditions.alertIsPresent()).accept();
		w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftshowall()));
		action.moveToElement(DraftRisk.Draftshowall()).click().build().perform();
		WebElement Dr1 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop1()));
		Select Draft1 = new Select(Dr1);
		Draft1.selectByVisibleText("3.0");
		WebElement Dr2 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop2()));
		Select Draft2 = new Select(Dr2);
		Draft2.selectByVisibleText("3.0");
		WebElement Dr3 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop3()));
		Select Draft3 = new Select(Dr3);
		Draft3.selectByVisibleText("3.0");
		WebElement Dr4 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop4()));
		Select Draft4 = new Select(Dr4);
		Draft4.selectByVisibleText("3.0");
		WebElement Dr5 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop5()));
		Select Draft5 = new Select(Dr5);
		Draft5.selectByVisibleText("3.0");
		WebElement Dr6 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop6()));
		Select Draft6 = new Select(Dr6);
		Draft6.selectByVisibleText("8.0");
		WebElement Dr7 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop7()));
		Select Draft7 = new Select(Dr7);
		Draft7.selectByVisibleText("10.0");
		WebElement Dr8 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop8()));
		Select Draft8 = new Select(Dr8);
		Draft8.selectByVisibleText("10.0");
		WebElement Dr9 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop9()));
		Select Draft9 = new Select(Dr9);
		Draft9.selectByVisibleText("3.0");
		WebElement Dr10 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop10()));
		Select Draft10 = new Select(Dr10);
		Draft10.selectByVisibleText("3.0");
		WebElement Dr11 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop11()));
		Select Draft11 = new Select(Dr11);
		Draft11.selectByVisibleText("2.0");
		WebElement Dr12 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop12()));
		Select Draft12 = new Select(Dr12);
		Draft12.selectByVisibleText("3.0");
		WebElement Dr13 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop13()));
		Select Draft13 = new Select(Dr13);
		Draft13.selectByVisibleText("3.0");
		WebElement Dr14 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop14()));
		Select Draft14 = new Select(Dr14);
		Draft14.selectByVisibleText("2.0");
		WebElement Dr15 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop15()));
		Select Draft15 = new Select(Dr15);
		Draft15.selectByVisibleText("3.0");
		WebElement Dr16 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop16()));
		Select Draft16 = new Select(Dr16);
		Draft16.selectByVisibleText("10.0");
		WebElement Dr17 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop17()));
		Select Draft17 = new Select(Dr17);
		Draft17.selectByVisibleText("4.0");
		WebElement Dr18 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop18()));
		Select Draft18 = new Select(Dr18);
		Draft18.selectByVisibleText("10.0");
		WebElement Dr19 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop19()));
		Select Draft19 = new Select(Dr19);
		Draft19.selectByVisibleText("5.0");
		WebElement Dr20 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop20()));
		Select Draft20 = new Select(Dr20);
		Draft20.selectByVisibleText("3.0");
		WebElement Dr21 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop21()));
		Select Draft21 = new Select(Dr21);
		Draft21.selectByVisibleText("5.0");
		WebElement Dr22 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop22()));
		Select Draft22 = new Select(Dr22);
		Draft22.selectByVisibleText("8.0");
		WebElement Dr23 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop23()));
		Select Draft23 = new Select(Dr23);
		Draft23.selectByVisibleText("5.0");
		WebElement Dr24 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop24()));
		Select Draft24 = new Select(Dr24);
		Draft24.selectByVisibleText("5.0");
		WebElement Dr25 = w.until(ExpectedConditions.visibilityOf(DraftRisk.Draftdrop25()));
		Select Draft25 = new Select(Dr25);
		Draft25.selectByVisibleText("6.0");
		w.until(ExpectedConditions.visibilityOf(DraftRisk.Saveandproceedbutton()));
		action.moveToElement(DraftRisk.Saveandproceedbutton()).click().build().perform();
		TakeSnap("Draft risk rating saving");
		w.until(ExpectedConditions.visibilityOf(DraftRisk.Controlrisksave()));
		action.moveToElement(DraftRisk.Controlrisksave()).click().build().perform();
		Thread.sleep(2000);
		TakeSnap("Risk matrix screen");
		driver.quit();
	}

}
