package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.AuditObservationPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class AuditObservation extends AuditObservationPage {
	
	ReadFromExcel Observation1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");
	@Test(priority=0)
	private void SaveAccountWiseAuditObservation() throws InterruptedException, IOException {
		test = extent.createTest("PNB Audit Observation Screen");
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
		AuditObservationPage Observation = PageFactory.initElements(driver, AuditObservationPage.class);
		w.until(ExpectedConditions.visibilityOf(Observation.Moduleselectionscreen()));
		action.moveToElement(Observation.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.CommencementSearch()));
		Observation.CommencementSearch().sendKeys(Observation1.getCellData(2, 0, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.AuditeeSelect()));
		action.moveToElement(Observation.AuditeeSelect()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.AuditButtonclick()));
		action.moveToElement(Observation.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.ExecutionClick()));
		action.moveToElement(Observation.ExecutionClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Observationclick()));
		action.moveToElement(Observation.Observationclick()).click().build().perform();
		WebElement productselect = w.until(ExpectedConditions.visibilityOf(Observation.Selectproduct()));
		Select P=new Select(productselect);
		P.selectByVisibleText("LOAN AND ADVANCES");
		Thread.sleep(2000);
		WebElement Accountprod = w.until(ExpectedConditions.visibilityOf(Observation.AccountProduct()));
		Select A=new Select(Accountprod);
		A.selectByVisibleText("10111201-Vehicle Loan");
		TakeSnap("Account selecting screen");
		w.until(ExpectedConditions.visibilityOf(Observation.Accountselect()));
		action.moveToElement(Observation.Accountselect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Secondlevelproduct()));
		action.moveToElement(Observation.Secondlevelproduct()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Nextbutton()));
		action.moveToElement(Observation.Nextbutton()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Thirdlevel()));
		action.moveToElement(Observation.Thirdlevel()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Nextbutton()));
		action.moveToElement(Observation.Nextbutton()).click().build().perform();
		
		WebElement CH1 = w.until(ExpectedConditions.visibilityOf(Observation.ChecklistNo1()));
		Select CHE1= new Select(CH1);
		CHE1.selectByVisibleText("No");
		WebElement In1 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income1=new Select(In1);
		Income1.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.IrregularityRemarks()));
		Observation.IrregularityRemarks().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.ChecklistSaveButton()));
		action.moveToElement(Observation.ChecklistSaveButton()).click().build().perform();
		
		WebElement CH2 = w.until(ExpectedConditions.visibilityOf(Observation.ChecklistNo2()));
		Select CHE2=new Select(CH2);
		CHE2.selectByVisibleText("No");
		WebElement In2 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income2=new Select(In2);
		Income2.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.IrregularityRemarks()));
		Observation.IrregularityRemarks().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.ChecklistSaveButton()));
		action.moveToElement(Observation.ChecklistSaveButton()).click().build().perform();
		
		WebElement CH3 = w.until(ExpectedConditions.visibilityOf(Observation.ChecklistNo3()));
		Select CHE3=new Select(CH3);
		CHE3.selectByVisibleText("No");
		WebElement In3 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income3=new Select(In3);
		Income3.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.IrregularityRemarks()));
		Observation.IrregularityRemarks().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.ChecklistSaveButton()));
		action.moveToElement(Observation.ChecklistSaveButton()).click().build().perform();
		
		WebElement CH4 = w.until(ExpectedConditions.visibilityOf(Observation.ChecklistNo4()));
		Select CHE4=new Select(CH4);
		CHE4.selectByVisibleText("No");
		WebElement In4 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income4=new Select(In4);
		Income4.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.IrregularityRemarks()));
		Observation.IrregularityRemarks().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.ChecklistSaveButton()));
		action.moveToElement(Observation.ChecklistSaveButton()).click().build().perform();
		
		WebElement CH5 = w.until(ExpectedConditions.visibilityOf(Observation.ChecklistNo5()));
		Select CHE5=new Select(CH5);
		CHE5.selectByVisibleText("No");
		w.until(ExpectedConditions.visibilityOf(Observation.IrregularityRemarks()));
		Observation.IrregularityRemarks().sendKeys(Observation1.getCellData(3, 0, 1));
		WebElement In5 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income5=new Select(In5);
		Income5.selectByVisibleText("YES");
		w.until(ExpectedConditions.visibilityOf(Observation.Incomebutton()));
		action.moveToElement(Observation.Incomebutton()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.Fromdate()));
		action.moveToElement(Observation.Fromdate()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.FromDateclick()));
		action.moveToElement(Observation.FromDateclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Todate()));
		action.moveToElement(Observation.Todate()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Todateclick()));
		action.moveToElement(Observation.Todateclick()).click().build().perform();
		WebElement Natureofin = w.until(ExpectedConditions.visibilityOf(Observation.Natureofincom()));
		Select NI=new Select(Natureofin);
		NI.selectByVisibleText("Processing Fees");
		WebElement until = w.until(ExpectedConditions.visibilityOf(Observation.AmountField()));
		Observation.AmountField().click();
		Observation.AmountField().sendKeys("15000");
		w.until(ExpectedConditions.visibilityOf(Observation.RemarksField()));
		Observation.RemarksField().sendKeys("Auditor Remarks");
		w.until(ExpectedConditions.visibilityOf(Observation.InSaveButton()));
		action.moveToElement(Observation.InSaveButton()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.ChecklistSaveButton()));
		action.moveToElement(Observation.ChecklistSaveButton()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.OverallChecklistSaveButton()));
		action.moveToElement(Observation.OverallChecklistSaveButton()).click().build().perform();
		TakeSnap("Account wise checklist saved");
		driver.quit();
	}

	

	@Test(priority=1)
	private void SaveGeneralBankingWiseAuditObservation() throws InterruptedException, IOException {
		test = extent.createTest("PNB Audit Observation Screen");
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
		AuditObservationPage Observation = PageFactory.initElements(driver, AuditObservationPage.class);
		w.until(ExpectedConditions.visibilityOf(Observation.Moduleselectionscreen()));
		action.moveToElement(Observation.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.CommencementSearch()));
		Observation.CommencementSearch().sendKeys(Observation1.getCellData(2, 0, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.AuditeeSelect()));
		action.moveToElement(Observation.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.AuditButtonclick()));
		action.moveToElement(Observation.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.ExecutionClick()));
		action.moveToElement(Observation.ExecutionClick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Observation.Observationclick()));
		action.moveToElement(Observation.Observationclick()).click().build().perform();
		WebElement AuditType = w.until(ExpectedConditions.visibilityOf(Observation.Audittypedropdown()));
		Select T=new Select(AuditType);
		T.selectByVisibleText("GENERAL BANKING");
		Thread.sleep(3000);
		w.until(ExpectedConditions.visibilityOf(Observation.GeneralBankingCheckbox()));
		action.moveToElement(Observation.GeneralBankingCheckbox()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.ClickNextButton()));
		action.moveToElement(Observation.ClickNextButton()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.GeneralBankingCheckbox()));
		action.moveToElement(Observation.GeneralBankingCheckbox()).click().build().perform();
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Observation.ClickNextButton()));
		action.moveToElement(Observation.ClickNextButton()).click().build().perform();
		Thread.sleep(2000);
		
		WebElement gen1 = w.until(ExpectedConditions.visibilityOf(Observation.Genchecklist1()));
		Select G1=new Select(gen1);
		G1.selectByVisibleText("No");
		WebElement In1 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income1=new Select(In1);
		Income1.selectByVisibleText("NO");
		WebElement Cat = w.until(ExpectedConditions.visibilityOf(Observation.Category()));
		Select CATE=new Select(Cat);
		CATE.selectByVisibleText("MEDIUM");
		w.until(ExpectedConditions.visibilityOf(Observation.Gentextbox()));
		Observation.Gentextbox().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.Genchecklistsavebutton()));
		action.moveToElement(Observation.Genchecklistsavebutton()).click().build().perform();
		Thread.sleep(2000);
		
		WebElement gen2 = w.until(ExpectedConditions.visibilityOf(Observation.Genchecklist2()));
		Select  G2=new Select(gen2);
		G2.selectByVisibleText("No");
		WebElement In2 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income2=new Select(In1);
		Income1.selectByVisibleText("NO");
		WebElement Cat1 = w.until(ExpectedConditions.visibilityOf(Observation.Category()));
		Select CATE1=new Select(Cat);
		CATE.selectByVisibleText("MEDIUM");
		w.until(ExpectedConditions.visibilityOf(Observation.Gentextbox()));
		Observation.Gentextbox().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.Genchecklistsavebutton()));
		action.moveToElement(Observation.Genchecklistsavebutton()).click().build().perform();
		Thread.sleep(2000);
		
		
		WebElement gen3 = w.until(ExpectedConditions.visibilityOf(Observation.Genchecklist3()));
		Select G3=new Select(gen3);
		G3.selectByVisibleText("No");
		WebElement In3 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income3=new Select(In1);
		Income1.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.NoOfSample()));
		Observation.NoOfSample().sendKeys("50");
		w.until(ExpectedConditions.visibilityOf(Observation.NoOfDiviation()));
		Observation.NoOfDiviation().sendKeys("50");
		w.until(ExpectedConditions.visibilityOf(Observation.Gentextbox()));
		Observation.Gentextbox().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.Genchecklistsavebutton()));
		action.moveToElement(Observation.Genchecklistsavebutton()).click().build().perform();
		Thread.sleep(2000);
		
		
		
		WebElement gen4 = w.until(ExpectedConditions.visibilityOf(Observation.Genchecklist4()));
		Select G4=new Select(gen4);
		G4.selectByVisibleText("No");
		WebElement In4 = w.until(ExpectedConditions.visibilityOf(Observation.InCmL()));
		Select Income4=new Select(In1);
		Income1.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Observation.NoOfSample()));
		Observation.NoOfSample().sendKeys("50");
		w.until(ExpectedConditions.visibilityOf(Observation.NoOfDiviation()));
		Observation.NoOfDiviation().sendKeys("50");
		w.until(ExpectedConditions.visibilityOf(Observation.Gentextbox()));
		Observation.Gentextbox().sendKeys(Observation1.getCellData(3, 0, 1));
		w.until(ExpectedConditions.visibilityOf(Observation.Genchecklistsavebutton()));
		action.moveToElement(Observation.Genchecklistsavebutton()).click().build().perform();
		TakeSnap("General Banking wise checklist saved");
		driver.quit();
	}
}


