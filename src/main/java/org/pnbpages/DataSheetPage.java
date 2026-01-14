package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;

public class DataSheetPage extends PnbBaseClass {

	@FindBy(xpath = "(//div[@class='cls_ms_module_name_wrap'])[1]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '1548-T-NAGAR')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//input[@type='text'])")
	WebElement BranchCodePass;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Review Datasheets'])")
	WebElement DatasheetClick;

	@FindBy(xpath = "(//a[text()='Review Data Sheet Entry'])")
	WebElement ReviewDatasheets;

	@FindBy(xpath = "(//button[text()='SAVE'])[1]")
	WebElement Save;

	@FindBy(xpath = "(//a[text()='    1.CASH'])")
	WebElement CashDatasheet1;

	@FindBy(xpath = "(//a[text()='    2.1(A). ATM CASH SURPRISE VERIFICATION REPORT'])")
	WebElement ATMCashDatasheet2;

	@FindBy(xpath = "(//a[text()='    4.Profile of the Branch'])")
	WebElement ProfileoftheBranch3;

	@FindBy(xpath = "(//a[text()='    6.Branch Business-B'])")
	WebElement BranchBusiness4;

	@FindBy(xpath = "(//a[text()='    7.Deposits'])")
	WebElement Deposits5;

	@FindBy(xpath = "(//a[text()='    8.Advances-A'])")
	WebElement Advances6;

	@FindBy(xpath = "(//a[text()='    9.Advances-B'])")
	WebElement AdvancesB7;

	@FindBy(xpath = "(//a[text()='    15.Monitoring-B'])")
	WebElement Monitoring8;

	@FindBy(xpath = "(//a[text()='    25.MISC -Format Of Operational Risk Event Reporting-C'])")
	WebElement MISCFormatOfOperational9;

	@FindBy(xpath = "(//a[text()='    27. MISC-Reconciliation of Accounts with other Banks-E'])")
	WebElement MISCReconciliationofAccounts10;

	@FindBy(xpath = "(//a[text()='    28.MISC-Sundry Accounts, Balancing of books, appraiser fees etc-F Datasheet'])")
	WebElement MISCSundryAccounts11;

	@FindBy(xpath = "(//a[text()='    34.DPN'])")
	WebElement DPN12;

	@FindBy(xpath = "(//a[text()='    35.Other Remarks'])")
	WebElement OtherRemarks13;

	@FindBy(xpath = "(//img[@src='images/delete.png'])")
	WebElement ATMDatasheetdelete;

	@FindBy(xpath = "(//iframe[@id='div-content-10097'])")
	WebElement Datasheet1;

	@FindBy(xpath = "(//iframe[@id='div-content-10098'])")
	WebElement Datasheet2;

	@FindBy(xpath = "(//iframe[@id='div-content-10021'])")
	WebElement Datasheet3;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10065'])")
	WebElement Datasheet4;

	@FindBy(xpath = "(//iframe[@id='div-content-10072'])")
	WebElement Datasheet5;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10087'])")
	WebElement Datasheet6;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10088'])")
	WebElement Datasheet7;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10063'])")
	WebElement Datasheet8;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10066'])")
	WebElement Datasheet9;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10069'])")
	WebElement Datasheet10;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10090'])")
	WebElement Datasheet11;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10202'])")
	WebElement Datasheet12;
	
	@FindBy(xpath = "(//iframe[@id='div-content-10203'])")
	WebElement Datasheet13;
	
	@FindBy(xpath = "(//input[@id='T1H8'])")
	WebElement Datasheet3Mandatory;
	
	@FindBy(xpath = "(//input[@id='T1H4S0'])")
	WebElement AccountNoField;
	
	@FindBy(xpath="(//input[@id='T1H2S0'])")
	WebElement Nameinput;
	
	@FindBy(xpath="(//input[@id='T1H3S0'])")
	WebElement Natureinput;
	
	@FindBy(xpath="(//input[@id='T1H4S0'])")
	WebElement AccountNoinput;
	
	@FindBy(xpath="(//select[@class='DROPDOWN '])[1]")
	WebElement DropDown1;
	
	@FindBy(xpath="(//select[@class='DROPDOWN '])[2]")
	WebElement DropDown2;
	
	@FindBy(xpath="(//input[@id='T5H3S0'])")
	WebElement Accountnoenter;
	
	@FindBy(xpath="(//input[@id='T1H2S0'])")
	WebElement Name1;
	
	@FindBy(xpath="(//input[@id='T1H3S0'])")
	WebElement Nature1;
	
	@FindBy(xpath="(//input[@id='T1H4S0'])")
	WebElement accountNo1;
	
	@FindBy(xpath="(//textarea[@id='T1H1'])")
	WebElement OtherRemarks;
	
	@FindBy(xpath="(//button[@type='button'])")
	WebElement Showauditee;


	@FindBy(xpath="(//i[@class='fa fa-home fa-2x'])")
	WebElement Homeclick;
	
	public WebElement OtherRemarks() {
		return OtherRemarks;
	}

	public WebElement tName1() {
		return Name1;
	}

	public WebElement Nature1() {
		return Nature1;
	}

	public WebElement AccountNo1() {
		return accountNo1;
	}

	public WebElement Accountnoenter() {
		return Accountnoenter;
	}

	public WebElement DropDown1() {
		return DropDown1;
	}

	public WebElement DropDown2() {
		return DropDown2;
	}

	public WebElement Nameinput() {
		return Nameinput;
	}

	public WebElement Natureinput() {
		return Natureinput;
	}

	public WebElement AccountNoinput() {
		return AccountNoinput;
	}

	public WebElement AccountNoField() {
		return AccountNoField;
	}

	public WebElement Datasheet4() {
		return Datasheet4;
	}

	public WebElement Datasheet5() {
		return Datasheet5;
	}

	public WebElement Datasheet6() {
		return Datasheet6;
	}

	public WebElement Datasheet7() {
		return Datasheet7;
	}

	public WebElement Datasheet8() {
		return Datasheet8;
	}

	public WebElement Datasheet9() {
		return Datasheet9;
	}

	public WebElement Datasheet10() {
		return Datasheet10;
	}

	public WebElement Datasheet11() {
		return Datasheet11;
	}

	public WebElement Datasheet12() {
		return Datasheet12;
	}

	public WebElement Datasheet13() {
		return Datasheet13;
	}

	public WebElement BranchBusiness4() {
		return BranchBusiness4;
	}

	public WebElement Deposits5() {
		return Deposits5;
	}

	public WebElement Advances6() {
		return Advances6;
	}

	public WebElement AdvancesB7() {
		return AdvancesB7;
	}

	public WebElement Monitoring8() {
		return Monitoring8;
	}

	public WebElement MISCFormatOfOperational9() {
		return MISCFormatOfOperational9;
	}

	public WebElement MISCReconciliationofAccounts10() {
		return MISCReconciliationofAccounts10;
	}

	public WebElement MISCSundryAccounts11() {
		return MISCSundryAccounts11;
	}

	public WebElement DPN12() {
		return DPN12;
	}

	public WebElement OtherRemarks13() {
		return OtherRemarks13;
	}

	public WebElement Datasheet3Mandatory() {
		return Datasheet3Mandatory;
	}

	public WebElement ATMDatasheetdelete() {
		return ATMDatasheetdelete;
	}

	public WebElement Datasheet3() {
		return Datasheet3;
	}

	public WebElement ProfileoftheBranch3() {
		return ProfileoftheBranch3;
	}

	public WebElement Datasheet2() {
		return Datasheet2;
	}

	public WebElement Datasheet1() {
		return Datasheet1;
	}

	public WebElement ReviewDatasheets() {
		return ReviewDatasheets;
	}

	public WebElement Save() {
		return Save;
	}

	public WebElement CashDatasheet1() {
		return CashDatasheet1;
	}

	public WebElement ATMCashDatasheet2() {
		return ATMCashDatasheet2;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement BranchCodePass() {
		return BranchCodePass;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement DatasheetClick() {
		return DatasheetClick;
	}

	public WebElement Showauditee() {
		return Showauditee;
	}

	public WebElement Homeclick() {
		return Homeclick;
	}

}
