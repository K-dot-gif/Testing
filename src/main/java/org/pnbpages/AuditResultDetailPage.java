package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class AuditResultDetailPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='General'])[1]")
	WebElement GeneralButtonClick;

	@FindBy(xpath = "(//a[text()='Audit Result Details'])[1]")
	WebElement Auditresultdetailsclick;

	@FindBy(xpath = "(//input[@id='branSearch'])")
	WebElement AuditResultDetailsSearchField;

	@FindBy(xpath = "(//li[contains(text(),'8526-CHENNAI')])")
	WebElement ResultDetailBranchSelection;

	@FindBy(xpath = "(//input[@id='8526'])")
	WebElement Branchselect;

	@FindBy(xpath = "(//img[@src='images/calendar.png'])[3]")
	WebElement ResultdetailDatePicker;

	@FindBy(xpath = "(//select[@class='datepick-month-year'])[2]")
	WebElement ResultDetailsMonthDateSelect;

	@FindBy(xpath = "/html/body/div[5]/div/div[2]/div/table/tbody/tr[3]/td[4]/a")
	WebElement DateSelect;

	@FindBy(xpath = "(//select[@id='resultDataList[1].riskCode'])")
	WebElement RiskDropDownSelect;

	@FindBy(xpath = "(//select[@id='resultDataList[1].riskType'])")
	WebElement RiskTrend;

	@FindBy(xpath = "(//img[@src='images/calendar.png'])[4]")
	WebElement DueDateSelect;

	@FindBy(xpath = "/html/body/div[5]/div/div[2]/div/table/tbody/tr[3]/td[5]/a")
	WebElement NextDateSelect;

	@FindBy(xpath = "(//input[@id='resultDataList[1].teamLeaderCode'])")
	WebElement AuditorNameSelect;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	WebElement CheckBoxSelect;

	@FindBy(xpath = "(//button[@type='button'])[3]")
	WebElement ResultDetailsSaveButton;

	@FindBy(xpath = "(//a[text()='ZAO Branch Mapping'])")
	WebElement ZAOMapping;

	@FindBy(xpath = "(//select[@id='zaoSelect'])")
	WebElement CircleforZAOMap;

	@FindBy(xpath = "(//a[@title='0699636'])//following::img[@src='images/edit.png']")
	WebElement UserClick;

	@FindBy(xpath = "(//input[@class='numalphs'])[2]")
	WebElement Branchsearch;

	@FindBy(xpath = "(//button[@onclick='saveZAOBranchMap();'])")
	WebElement ZAOmappingSave;

	public WebElement CircleforZAOMap() {
		return CircleforZAOMap;
	}

	public WebElement UserClick() {
		return UserClick;
	}

	public WebElement Branchselect() {
		return Branchselect;
	}

	public WebElement Branchsearch() {
		return Branchsearch;
	}

	public WebElement ZAOmappingSave() {
		return ZAOmappingSave;
	}

	public WebElement ZAOMapping() {
		return ZAOMapping;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement GeneralButtonClick() {
		return GeneralButtonClick;
	}

	public WebElement Auditresultdetailsclick() {
		return Auditresultdetailsclick;
	}

	public WebElement AuditResultDetailsSearchField() {
		return AuditResultDetailsSearchField;
	}

	public WebElement ResultDetailBranchSelection() {
		return ResultDetailBranchSelection;
	}

	public WebElement ResultdetailDatePicker() {
		return ResultdetailDatePicker;
	}

	public WebElement ResultDetailsMonthDateSelect() {
		return ResultDetailsMonthDateSelect;
	}

	public WebElement DateSelect() {
		return DateSelect;
	}

	public WebElement RiskDropDownSelect() {
		return RiskDropDownSelect;
	}

	public WebElement RiskTrend() {
		return RiskTrend;
	}

	public WebElement DueDateSelect() {
		return DueDateSelect;
	}

	public WebElement NextDateSelect() {
		return NextDateSelect;
	}

	public WebElement AuditorNameSelect() {
		return AuditorNameSelect;
	}

	public WebElement CheckBoxSelect() {
		return CheckBoxSelect;
	}

	public WebElement ResultDetailsSaveButton() {
		return ResultDetailsSaveButton;
	}

}
