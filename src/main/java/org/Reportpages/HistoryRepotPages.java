package org.Reportpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HistoryRepotPages extends PnbBaseClass{
	
	@FindBy(xpath="(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselection;
	
	@FindBy(xpath="(//div[text()='History Report'])")
	WebElement HistoryReport;
	
	@FindBy(xpath="(//a[text()='Final Audit Report'])")
	WebElement Finalauditreport;
	
	@FindBy(xpath="(//select[@id='historyBranchCode'])")
	WebElement branchCode;
	
	@FindBy(xpath="(//select[@id='commenceDate'])")
	WebElement AuditDate;
	
	@FindBy(xpath="(//button[@type='button'])")
	WebElement Generatebutton;

	public WebElement Generatebutton() {
		return Generatebutton;
	}

	public WebElement AuditDate() {
		return AuditDate;
	}

	public WebElement Moduleselection() {
		return Moduleselection;
	}

	public WebElement HistoryReport() {
		return HistoryReport;
	}

	public WebElement FinalAuditReport() {
		return Finalauditreport;
	}

	public WebElement BranchCode() {
		return branchCode;
	}
}
