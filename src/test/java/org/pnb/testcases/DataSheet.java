package org.pnb.testcases;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.PNB.ConstantClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.DataSheetPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;
import ReadFromExcel.ReadFromExcel;
import lombok.Data;

public class DataSheet extends DataSheetPage {
	
	
	ReadFromExcel Data1 = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void SaveDataSheet() throws InterruptedException, IOException {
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
		DataSheetPage framework = PageFactory.initElements(iframe, DataSheetPage.class);
		DataSheetPage Data = PageFactory.initElements(driver, DataSheetPage.class);
		w.until(ExpectedConditions.visibilityOf(Data.Moduleselectionscreen()));
		action.moveToElement(Data.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Data.BranchCodePass()));
		Data.BranchCodePass().sendKeys(Data1.getCellData(0, 6, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(Data.AuditeeSelect()));
		action.moveToElement(Data.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Data.AuditButtonclick()));
		action.moveToElement(Data.AuditButtonclick()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(Data.DatasheetClick()));
		action.moveToElement(Data.DatasheetClick()).click().build().perform();
		//w.until(ExpectedConditions.visibilityOf(Data.RBIADatasheet()));
		//action.moveToElement(Data.RBIADatasheet()).click().build().perform();
		// 1.Cash Datasheet
		w.until(ExpectedConditions.visibilityOf(Data.CashDatasheet1()));
		action.moveToElement(Data.CashDatasheet1()).click().build().perform();
		frameSwitch(Data.Datasheet1());
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		// 2.ATM CASH SURPRISE
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.ATMCashDatasheet2()));
		action.moveToElement(Data.ATMCashDatasheet2()).click().build().perform();
		frameSwitch(Data.Datasheet2());
		w.until(ExpectedConditions.visibilityOf(Data.ATMDatasheetdelete()));
		action.moveToElement(Data.ATMDatasheetdelete()).click().build().perform(); 
		//3ProfileoftheBranch
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.ProfileoftheBranch3()));
		action.moveToElement(Data.ProfileoftheBranch3()).click().build().perform();
		frameSwitch(Data.Datasheet3());
		w.until(ExpectedConditions.visibilityOf(Data.Datasheet3Mandatory()));
		Data.Datasheet3Mandatory().sendKeys(Data1.getCellData(1, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		driver.switchTo().defaultContent();
		//4BranchBusiness
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.BranchBusiness4()));
		action.moveToElement(Data.BranchBusiness4()).click().build().perform();
		frameSwitch(Data.Datasheet4());
		w.until(ExpectedConditions.visibilityOf(Data.AccountNoField()));
		Data.AccountNoField().sendKeys(Data1.getCellData(1, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//5Deposits
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.Deposits5()));
		action.moveToElement(Data.Deposits5()).click().build().perform();
		frameSwitch(Data.Datasheet5());
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//6Advances
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.Advances6()));
		action.moveToElement(Data.Advances6()).click().build().perform();
		frameSwitch(Data.Datasheet6());
		w.until(ExpectedConditions.visibilityOf(Data.Nameinput()));
		Data.Nameinput().sendKeys(Data1.getCellData(1, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Natureinput()));
		Data.Natureinput().sendKeys(Data1.getCellData(1, 4, 1));
		w.until(ExpectedConditions.visibilityOf(Data.AccountNoField()));
		Data.AccountNoField().sendKeys(Data1.getCellData(1, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//7AdvancesB
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.AdvancesB7()));
		action.moveToElement(Data.AdvancesB7()).click().build().perform();
		frameSwitch(Data.Datasheet7());
		WebElement D1 = w.until(ExpectedConditions.visibilityOf(Data.DropDown1()));
		Select DR1=new Select(D1);
		DR1.selectByVisibleText("YES");
		WebElement D2 = w.until(ExpectedConditions.visibilityOf(Data.DropDown2()));
		Select DR2=new Select(D2);
		DR2.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//8Monitoring
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.Monitoring8()));
		action.moveToElement(Data.Monitoring8()).click().build().perform();
		frameSwitch(Data.Datasheet8());
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//9MISCFormatOfOperational
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.MISCFormatOfOperational9()));
		action.moveToElement(Data.MISCFormatOfOperational9()).click().build().perform();
		frameSwitch(Data.Datasheet9());
		w.until(ExpectedConditions.visibilityOf(Data.Accountnoenter()));
		Data.Accountnoenter().sendKeys(Data1.getCellData(1, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//10MISCReconciliationofAccounts
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.MISCReconciliationofAccounts10()));
		action.moveToElement(Data.MISCReconciliationofAccounts10()).click().build().perform();
		frameSwitch(Data.Datasheet10());
		WebElement D11 = w.until(ExpectedConditions.visibilityOf(Data.DropDown1()));
		Select DR11=new Select(D11);
		DR11.selectByVisibleText("NO");
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//11MISCSundryAccounts
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.MISCSundryAccounts11()));
		action.moveToElement(Data.MISCSundryAccounts11()).click().build().perform();
		frameSwitch(Data.Datasheet11());
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//12DPN
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.DPN12()));
		action.moveToElement(Data.DPN12()).click().build().perform();
		frameSwitch(Data.Datasheet12());
		w.until(ExpectedConditions.visibilityOf(Data.tName1()));
		Data.tName1().sendKeys(Data1.getCellData(1, 1, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Nature1()));
		Data.Nature1().sendKeys(Data1.getCellData(1, 4, 1));
		w.until(ExpectedConditions.visibilityOf(Data.AccountNo1()));
		Data.AccountNo1().sendKeys(Data1.getCellData(1, 3, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		//13OtherRemarks
		driver.switchTo().defaultContent();
		w.until(ExpectedConditions.visibilityOf(Data.OtherRemarks13()));
		action.moveToElement(Data.OtherRemarks13()).click().build().perform();
		frameSwitch(Data.Datasheet13());
		w.until(ExpectedConditions.visibilityOf(Data.OtherRemarks()));
		Data.OtherRemarks().sendKeys(Data1.getCellData(1, 5, 1));
		w.until(ExpectedConditions.visibilityOf(Data.Save()));
		action.moveToElement(Data.Save()).click().build().perform();
		TakeSnap("Overall data sheet saving");
		driver.close();
		driver.quit();
		

	}
}
