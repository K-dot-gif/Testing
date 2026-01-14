package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AuditCommencementPage extends PnbBaseClass {

	@FindBy(xpath = "(//div[@title='Click to select Risk Based Internal Audit '])[1]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//input[@id='branchsearch'])")
	WebElement CommencementSearch;

	@FindBy(xpath = "(//a[text()='6633-CHENNAI'])")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Execution'])")
	WebElement AuditExecutionClick;

	@FindBy(xpath = "(//a[text()='Audit Commencement'])")
	WebElement AuditCommencementClick;

	@FindBy(xpath = "(//select[@id='creditLimitType'])")
	WebElement CreditOfTheBranch;

	@FindBy(xpath = "(//input[@value='SAVE'])")
	WebElement AuditCommenceSaveButton;
	
	@FindBy(xpath="(//div[text()='Utilities'])")
	WebElement UtilitiesSelect;
	
	@FindBy(xpath="(//a[text()='Load Accounts from CBS to Ethic'])")
	WebElement AccountCbsToEthic;
	
	@FindBy(xpath="(//a[text()='Load DataSheets Data From CBS to eTHIC'])")
	WebElement DatasheetfromCBS;
	

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement CommencementSearch() {
		return CommencementSearch;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement AuditExecutionClick() {
		return AuditExecutionClick;
	}

	public WebElement AuditCommencementClick() {
		return AuditCommencementClick;
	}

	public WebElement CreditOfTheBranch() {
		return CreditOfTheBranch;
	}

	public WebElement AuditCommenceSaveButton() {
		return AuditCommenceSaveButton;
	}
}
