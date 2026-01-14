package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PnbPlanpage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//select[@id='planType'])")
	WebElement PlanTypeDropDown;

	@FindBy(xpath = "(//select[@id='period'])")
	WebElement QuaterDropDown;

	@FindBy(xpath = "(//select[@id='finYear'])")
	WebElement FinancialYearDropdown;

	@FindBy(xpath = "(//input[@type='text'])")
	WebElement branchCodename;

	@FindBy(xpath = "(//button[@id='savedata'])")
	WebElement AuditplanSaveButton;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Plan & Schedule'])")
	WebElement Auditplanschedule;

	@FindBy(xpath = "(//a[text()='Audit Plan'])")
	WebElement Auditplan;

	@FindBy(xpath = "(//select[@id='zoneCode'])")
	WebElement CircleDropDown;
	
	@FindBy(xpath="(//input[@id='done6633'])")
	WebElement BranchSelection;
	
	@FindBy(xpath="(//a[text()='Audit Plan Authorization'])")
	WebElement AuditPlanAutharization;
	
	@FindBy(xpath="(//img[@id='change_icon'])[1]")
	WebElement Quickaccessmenu;
	
	public WebElement Quickaccessmenu() {
		return Quickaccessmenu;
	}
	
	public WebElement AuditPlanAutharization() {
		return AuditPlanAutharization;
	}

	public WebElement BranchSelection() {
		return BranchSelection;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement Auditplanschedule() {
		return Auditplanschedule;
	}

	public WebElement Auditplan() {
		return Auditplan;
	}

	public WebElement CircleDropDown() {
		return CircleDropDown;
	}

	public WebElement PlanTypeDropDown() {
		return PlanTypeDropDown;
	}

	public WebElement QuaterDropDown() {
		return QuaterDropDown;
	}

	public WebElement FinancialYearDropdown() {
		return FinancialYearDropdown;
	}

	public WebElement BranchCodename() {
		return branchCodename;
	}

	public WebElement AuditplanSaveButton() {
		return AuditplanSaveButton;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

}
