package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddAccountPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//input[@id='branchsearch'])")
	WebElement CommencementSearch;

	@FindBy(xpath = "(//a[text()='6633-CHENNAI'])")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Account Details'])")
	WebElement AccountDetailsClick;

	@FindBy(xpath = "(//a[text()='Add Account'])")
	WebElement AddAccountClick;

	@FindBy(xpath = "(//select[@id='parentProdCode'])")
	WebElement Producttypeselect;

	@FindBy(xpath = "(//select[@id='prodCode'])")
	WebElement ProduceCodeSelect;

	@FindBy(xpath = "(//button[text()='Add'])")
	WebElement ClickAddButton;

	@FindBy(xpath = "(//select[@id='prodcode'])")
	WebElement AccountProduceSelect;

	@FindBy(xpath = "(//input[@type='text'])[1]")
	WebElement AccountNumber;

	@FindBy(xpath = "(//input[@id='acctNm0'])")
	WebElement AccountName;

	@FindBy(xpath = "(//input[@id='grpId0'])")
	WebElement CustomerID;

	@FindBy(xpath = "(//select[@id='sanctionType0'])")
	WebElement SanctionType;

	@FindBy(xpath = "(//select[@id='constitution0'])")
	WebElement ContitutionType;

	@FindBy(xpath = "(//img[@class='datepick-trigger'])[1]")
	WebElement OpenDate;

	@FindBy(xpath = "(//a[@title='Select Tuesday, Jan 3, 2023'])")
	WebElement OpenDateSelect;

	@FindBy(xpath = "(//img[@class='datepick-trigger'])[2]")
	WebElement SanctionDate;

	@FindBy(xpath = "(//a[@title='Select Wednesday, May 3, 2023'])")
	WebElement SanctionDateSelect;
	
	@FindBy(xpath = "(//input[@id='sancLimit0'])")
	WebElement SanctionAmount;

	@FindBy(xpath = "(//input[@id='outBal0'])")
	WebElement OutStandingBalance;

	@FindBy(xpath = "(//button[@onclick='saveData();'])")
	WebElement AddAccountsaveButton;

	@FindBy(xpath = "(//div[text()='Utilities'])")
	WebElement UtilitiesClick;

	@FindBy(xpath = "(//a[text()='Load DataSheets Data From CBS to eTHIC'])")
	WebElement DataSheettransfer;

	@FindBy(xpath = "(//button[text()='Proceed'])")
	WebElement ProceedButtonClick;
	
	@FindBy(xpath="(//a[text()='Accounts'])")
	WebElement AccountsMenu;
	
	@FindBy(xpath="(//a[text()='Accounts Upload from File'])")
	WebElement Accountupload;
	
	@FindBy(xpath="(//button[text()='Proceed'])")
	WebElement Proceed;
	
	public WebElement Choosefile() {
		return choosefile;
	}

	public WebElement Proceed() {
		return Proceed;
	}

	@FindBy(xpath="(//span[text()='Choose File'])")
	WebElement choosefile;
	
	public WebElement Accountupload() {
		return Accountupload;
	}

	public WebElement AccountsMenu() {
		return AccountsMenu;
	}

	public WebElement Utilities() {
		return Utilities;
	}

	@FindBy(xpath="(//Select[@class='datepick-month-year'])[1]")
	WebElement Opendatemonthselect;
	
	@FindBy(xpath="(//Select[@class='datepick-month-year'])[2]")
	WebElement SanctionDate2;
	
	@FindBy(xpath="(//div[text()='Utilities'])")
	WebElement Utilities;

	public WebElement Opendatemonthselect() {
		return Opendatemonthselect;
	}

	public void setOpendatemonthselect(WebElement opendatemonthselect) {
		Opendatemonthselect = opendatemonthselect;
	}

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

	public WebElement AccountDetailsClick() {
		return AccountDetailsClick;
	}

	public WebElement AddAccountClick() {
		return AddAccountClick;
	}

	public WebElement Producttypeselect() {
		return Producttypeselect;
	}

	public WebElement ProduceCodeSelect() {
		return ProduceCodeSelect;
	}

	public WebElement ClickAddButton() {
		return ClickAddButton;
	}

	public WebElement AccountProduceSelect() {
		return AccountProduceSelect;
	}

	public WebElement AccountNumber() {
		return AccountNumber;
	}

	public WebElement AccountName() {
		return AccountName;
	}

	public WebElement CustomerID() {
		return CustomerID;
	}

	public WebElement SanctionType() {
		return SanctionType;
	}

	public WebElement ContitutionType() {
		return ContitutionType;
	}

	public WebElement OpenDate() {
		return OpenDate;
	}

	public WebElement OpenDateSelect() {
		return OpenDateSelect;
	}

	public WebElement SanctionDate() {
		return SanctionDate;
	}

	public WebElement SanctionDateSelect() {
		return SanctionDateSelect;
	}

	public WebElement SanctionAmount() {
		return SanctionAmount;
	}

	public WebElement OutStandingBalance() {
		return OutStandingBalance;
	}

	public WebElement AddAccountsaveButton() {
		return AddAccountsaveButton;
	}

	public WebElement UtilitiesClick() {
		return UtilitiesClick;
	}

	public WebElement DataSheettransfer() {
		return DataSheettransfer;
	}

	public WebElement ProceedButtonClick() {
		return ProceedButtonClick;
	}

}
