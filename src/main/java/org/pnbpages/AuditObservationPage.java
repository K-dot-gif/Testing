package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AuditObservationPage extends PnbBaseClass  {
	
	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;
	@FindBy(xpath = "(//a[text()='1615-CHENNIA'])")
	WebElement AuditeeSelect;
	
	@FindBy(xpath = "(//input[@id='branchsearch'])")
	WebElement CommencementSearch;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;
	
	@FindBy(xpath="(//a[text()='Audit Execution'])")
	WebElement ExecutionClick;
	
	@FindBy(xpath="(//a[text()='Audit Observation'])")
	WebElement Observationclick;
	
	@FindBy(xpath="(//select[@id='productType'])")
	WebElement selectproduct;
	
	@FindBy(xpath="(//select[@id='acctProduct'])")
	WebElement AccountProduct;
	
	@FindBy(xpath="(//input[@value='1717280000000666'])")
	WebElement Accountselect;
	
	@FindBy (xpath="(//select[@id='irrSelect0'])")
	WebElement ChecklistNo1;
	
	@FindBy (xpath="(//select[@id='irrSelect1'])")
	WebElement ChecklistNo2;
	
	@FindBy (xpath="(//select[@id='irrSelect2'])")
	WebElement ChecklistNo3;
	
	@FindBy (xpath="(//select[@id='irrSelect3'])")
	WebElement ChecklistNo4;
	
	@FindBy (xpath="(//textarea[@id='auditorcomnts'])")
	WebElement IrregularityRemarks;
	
	@FindBy (xpath="(//button[text()='SAVE'])[1]")
	WebElement ChecklistSaveButton;
	
	@FindBy (xpath="(//button[@id='saveprodbtn'])")
	WebElement OverallChecklistSaveButton;
	
	@FindBy(xpath="(//select[@class='levOneShow genBank'])")
	WebElement Audittypedropdown;
	
	@FindBy(xpath="(//input[@id='prodSelectAll'])")
	WebElement GeneralBankingCheckbox;
	
	@FindBy(xpath="(//button[@id='nextbtn'])")
	WebElement ClickNextButton;
	
	@FindBy(xpath="(//input[@onclick='prodCheckAll(this);'])")
	WebElement SelectAllProduct;
	
	@FindBy(xpath="(//select[@id='irrSelect0'])")
	WebElement genchecklist1;
	
	@FindBy(xpath="(//select[@id='irrSelect1'])")
	WebElement genchecklist2;
	
	@FindBy(xpath="(//select[@id='irrSelect2'])")
	WebElement genchecklist3;
	
	@FindBy(xpath="(//select[@id='irrSelect3'])")
	WebElement genchecklist4;
	
	@FindBy(xpath="(//button[@id='saveprodbtn'])")
	WebElement genoverallSaveButton;
	
	@FindBy(xpath="(//select[@name='audRisk'])")
	WebElement genNoDropdown;
	
	@FindBy(xpath="(//textarea[@id='auditorcomnts'])")
	WebElement gentextbox;
	
	@FindBy(xpath="(//button[@onclick='auditObsSave();'])")
	WebElement genchecklistsavebutton;
	
	@FindBy(xpath="(//input[@id='prodSelectAll'])")
	WebElement Secondlevelproduct;
	
	public WebElement ChecklistNo5() {
		return ChecklistNo5;
	}

	@FindBy(xpath="(//input[@id='prodSelectAll'])")
	WebElement Thirdlevel;
	
	@FindBy(xpath="(//select[@id='inco'])")
	WebElement InCmL;
	
	@FindBy(xpath="(//input[@onclick='getIncomeLeakage();'])")
	WebElement Incomebutton;
	
	@FindBy(xpath="(//select[@id='irrSelect4'])")
	WebElement ChecklistNo5;
	
	@FindBy(xpath="(//input[@id='fromDate0'])")
	WebElement Fromdate;
	
	@FindBy(xpath="(//a[@title='Select Wednesday, Nov 1, 2023'])")
	WebElement FromDateclick;
	
	@FindBy(xpath="(//input[@id='toDate0'])")
	WebElement Todate;
	
	@FindBy(xpath="(//a[@title='Select Thursday, Nov 30, 2023'])")
	WebElement Todateclick;
	
	@FindBy(xpath="(//select[@id='inkNatureSelect0'])")
	WebElement Natureofincom;
	
	@FindBy(xpath="(//input[@id='incLeakDetect0'])")
	WebElement AmountField;
	
	@FindBy(xpath="(//input[@id='audRemarks0'])")
	WebElement RemarksField;
	
	public WebElement NoOfSample() {
		return NoOfSample;
	}

	public WebElement NoOfDiviation() {
		return NoOfDiviation;
	}

	@FindBy(xpath="(//button[@id='savevlkg'])")
	WebElement InSaveButton;
	
	@FindBy(xpath="(//select[@id='audRisk'])")
	WebElement Category;
	
	@FindBy(xpath="(//input[@class='numInts'])[1]")
	WebElement NoOfSample;
	
	@FindBy(xpath="(//input[@class='numInts'])[2]")
	WebElement NoOfDiviation;
	
	public WebElement Category() {
		return Category;
	}

	public WebElement InSaveButton() {
		return InSaveButton;
	}

	public WebElement RemarksField() {
		return RemarksField;
	}

	public WebElement AmountField() {
		return AmountField;
	}

	public WebElement Natureofincom() {
		return Natureofincom;
	}

	public WebElement Fromdate() {
		return Fromdate;
	}

	public WebElement FromDateclick() {
		return FromDateclick;
	}

	public WebElement Todate() {
		return Todate;
	}

	public WebElement Todateclick() {
		return Todateclick;
	}

	public WebElement Incomebutton() {
		return Incomebutton;
	}
	
	public WebElement InCmL() {
		return InCmL;
	}

	public WebElement Thirdlevel() {
		return Thirdlevel;
	}

	@FindBy(xpath="(//button[@id='nextbtn'])")
	WebElement Nextbutton;
	
	
	public WebElement Nextbutton() {
		return Nextbutton;
	}

	public WebElement Secondlevelproduct() {
		return Secondlevelproduct;
	}

	public WebElement GenNoDropdown() {
		return genNoDropdown;
	}

	public WebElement Gentextbox() {
		return gentextbox;
	}

	public WebElement Genchecklistsavebutton() {
		return genchecklistsavebutton;
	}

	public WebElement GeneralBankingCheckbox() {
		return GeneralBankingCheckbox;
	}

	public WebElement ClickNextButton() {
		return ClickNextButton;
	}

	public WebElement SelectAllProduct() {
		return SelectAllProduct;
	}

	public WebElement Genchecklist1() {
		return genchecklist1;
	}

	public WebElement Genchecklist2() {
		return genchecklist2;
	}

	public WebElement Genchecklist3() {
		return genchecklist3;
	}

	public WebElement Genchecklist4() {
		return genchecklist4;
	}

	public WebElement GenoverallSaveButton() {
		return genoverallSaveButton;
	}

	public WebElement Audittypedropdown() {
		return Audittypedropdown;
	}

	public WebElement ChecklistSaveButton() {
		return ChecklistSaveButton;
	}

	public WebElement OverallChecklistSaveButton() {
		return OverallChecklistSaveButton;
	}

	public WebElement ChecklistNo1() {
		return ChecklistNo1;
	}

	public WebElement ChecklistNo2() {
		return ChecklistNo2;
	}

	public WebElement ChecklistNo3() {
		return ChecklistNo3;
	}

	public WebElement ChecklistNo4() {
		return ChecklistNo4;
	}

	public WebElement IrregularityRemarks() {
		return IrregularityRemarks;
	}

	public WebElement Accountselect() {
		return Accountselect;
	}

	public WebElement Selectproduct() {
		return selectproduct;
	}

	public WebElement AccountProduct() {
		return AccountProduct;
	}

	public WebElement ExecutionClick() {
		return ExecutionClick;
	}

	public WebElement Observationclick() {
		return Observationclick;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement CommencementSearch() {
		return CommencementSearch;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}
}
