package org.pnb.testcases;

import java.io.IOException;

import org.PNB.ConstantClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.AddAccountPage;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class AccountUploadScreen extends AddAccountPage {

	ReadFromExcel Account = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	public void SaveAddAccountPositiveFlow() throws IOException, InterruptedException {
		test = extent.createTest("PNB Add Account Screen");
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
		AddAccountPage AccountAdd = PageFactory.initElements(driver, AddAccountPage.class);
		w.until(ExpectedConditions.visibilityOf(AccountAdd.Moduleselectionscreen()));
		action.moveToElement(AccountAdd.Moduleselectionscreen()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AccountAdd.CommencementSearch()));
		AccountAdd.CommencementSearch().sendKeys(Account.getCellData(2, 0, 1));
		Thread.sleep(2000);
		w.until(ExpectedConditions.visibilityOf(AccountAdd.AuditeeSelect()));
		action.moveToElement(AccountAdd.AuditeeSelect()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AccountAdd.Utilities()));
		action.moveToElement(AccountAdd.Utilities()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AccountAdd.AccountsMenu()));
		action.moveToElement(AccountAdd.AccountsMenu()).click().build().perform();
		w.until(ExpectedConditions.visibilityOf(AccountAdd.Accountupload()));
		action.moveToElement(AccountAdd.Accountupload()).click().build().perform();
		driver.findElement(By.xpath("(//input[@id='fileName'])")).sendKeys("D:\\CUB CAAM\\account file\\CAAM ACCT UPLOAD FILE - C.txt");
		w.until(ExpectedConditions.visibilityOf(AccountAdd.Proceed()));
		action.moveToElement(AccountAdd.Proceed()).click().build().perform();
		driver.quit();
	}
}
