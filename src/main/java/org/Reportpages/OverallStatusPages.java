package org.Reportpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OverallStatusPages extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselection;
	
	@FindBy(xpath = "(//button[@id='details-button'])")
	WebElement Advancebutton;
	
	@FindBy(xpath = "(//a[@id='proceed-link'])")
	WebElement proceedbutton;
	
	@FindBy(xpath = "(//input[@id='branchsearch'])")
	WebElement CommencementSearch;

	@FindBy(xpath = "(//div[text()='Reports'])")
	WebElement Reports;

	@FindBy(xpath = "(//a[text()='Status Report'])")
	WebElement StatusReport;

	@FindBy(xpath = "(//a[text()='Overall Status Report'])")
	WebElement overallreport;

	@FindBy(xpath = "(//a[text()='Audit Reports'])")
	WebElement Auditreport;

	@FindBy(xpath = "(//a[text()='Audit Observation Report'])")
	WebElement Observationirregularityreport;

	@FindBy(xpath = "(//a[text()='Final_Audit_Report'])")
	WebElement Finalreport;

	@FindBy(xpath = "(//a[text()='Data Sheet Report'])")
	WebElement DataSheet;

	@FindBy(xpath = "(//a[text()='Spot Rectifications Done Report'])")
	WebElement Spotrectificationdonereport;

	@FindBy(xpath = "(//a[text()='Spot Rectifications Not Done Report'])")
	WebElement Spotrectificationnotdonereport;

	@FindBy(xpath = "(//a[text()='Audit Reports'])")
	WebElement AuduitReport;

	@FindBy(xpath = "(//a[text()='Observations Pending for Authorization Report'])")
	WebElement pendingforauthorization;

	@FindBy(xpath = "(//a[text()='Draft Risk Rating Work Sheet Report'])")
	WebElement DraftRiskratingworksheetReport;

	@FindBy(xpath = "(//a[text()='Final Risk Rating Work Sheet Report'])")
	WebElement RiskRatingworksheet;

	@FindBy(xpath = "(//a[text()='Account Sampling Report'])")
	WebElement Accountsampling;

	@FindBy(xpath = "(//a[text()='Accounts and Areas Not taken up for Audit Report'])")
	WebElement Accountareanottakenforaudit;

	@FindBy(xpath = "(//a[text()='General Report'])")
	WebElement General;

	@FindBy(xpath = "(//a[text()='Income Leakage Report'])")
	WebElement Incomeleakagereport;

	@FindBy(xpath = "(//a[text()='Compliance Report'])")
	WebElement Compliancereport;

	@FindBy(xpath = "(//a[text()='Auditee  Maker Compliance Pending Report'])")
	WebElement Auditeereplyreport;

	@FindBy(xpath = "(//a[text()='Auditee Checker Compliance Pending Report'])")
	WebElement Pendingforauthorizationreport;

	@FindBy(xpath = "(//a[text()='Concurrent Auditors Compliance Pending Report'])")
	WebElement Auditorcompliancependingreport;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement pendingforauthorizationtext;
	
	@FindBy(xpath="Audit Observation Report")
	WebElement AuditObservationReporttext;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement Spotrectificationdonetext;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement Spotrectificationnotdonetext;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement AuthPendText;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement Accountandareatext;
	
	@FindBy(xpath="(//div[@class='menuname'])")
	WebElement Incomeleakagetext;
	
	
	
	
	
	
	
	
	public WebElement Incomeleakagetext() {
		return Incomeleakagetext;
	}

	public WebElement Accountandareatext() {
		return Accountandareatext;
	}

	public WebElement AuthPendText() {
		return AuthPendText;
	}

	public WebElement Spotrectificationnotdonetext() {
		return Spotrectificationnotdonetext;
	}

	public WebElement Spotrectificationdonetext() {
		return Spotrectificationdonetext;
	}

	public WebElement AuditObservationReporttext() {
		return AuditObservationReporttext;
	}

	public WebElement Pendingforauthorizationtext() {
		return pendingforauthorizationtext;
	}

	public WebElement Advancebutton() {
		return Advancebutton;
	}

	public WebElement Proceedbutton() {
		return proceedbutton;
	}

	public WebElement Compliancereport() {
		return Compliancereport;
	}

	public WebElement Auditeereplyreport() {
		return Auditeereplyreport;
	}

	public WebElement Pendingforauthorizationreport() {
		return Pendingforauthorizationreport;
	}

	public WebElement Auditorcompliancependingreport() {
		return Auditorcompliancependingreport;
	}

	public WebElement Accountareanottakenforaudit() {
		return Accountareanottakenforaudit;
	}

	public WebElement General() {
		return General;
	}

	public WebElement Incomeleakagereport() {
		return Incomeleakagereport;
	}

	public WebElement Accountsampling() {
		return Accountsampling;
	}

	public WebElement AuduitReport() {
		return AuduitReport;
	}

	public WebElement Pendingforauthorization() {
		return pendingforauthorization;
	}

	public WebElement DraftRiskratingworksheetReport() {
		return DraftRiskratingworksheetReport;
	}

	public WebElement RiskRatingworksheet() {
		return RiskRatingworksheet;
	}

	public WebElement Spotrectificationdonereport() {
		return Spotrectificationdonereport;
	}

	public WebElement Spotrectificationnotdonereport() {
		return Spotrectificationnotdonereport;
	}

	public WebElement DataSheet() {
		return DataSheet;
	}

	public WebElement Finalreport() {
		return Finalreport;
	}

	public WebElement Auditreport() {
		return Auditreport;
	}

	public WebElement Observationirregularityreport() {
		return Observationirregularityreport;
	}

	public WebElement Moduleselection() {
		return Moduleselection;
	}

	public WebElement StatusReport() {
		return StatusReport;
	}

	public WebElement Overallreport() {
		return overallreport;
	}

	public WebElement CommencementSearch() {
		return CommencementSearch;
	}

	public WebElement Reports() {
		return Reports;
	}

}
