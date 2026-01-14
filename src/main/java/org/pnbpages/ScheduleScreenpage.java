package org.pnbpages;

import java.awt.List;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class ScheduleScreenpage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Plan & Schedule'])")
	WebElement Auditplanschedule;

	@FindBy(xpath = "(//a[text()='Audit Plan'])")
	WebElement Auditplan;

	@FindBy(xpath = "(//a[text()='Audit Schedule'])")
	WebElement Auditscheduleclick;

	@FindBy(xpath = "(//input[@id='searchid'])")
	WebElement AuditPointSearchField;

	@FindBy(xpath = "(//select[@id='zoneCode'])")
	WebElement Auditschedulecircledropdown;

	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement generateButtonClick;

	@FindBy(xpath = "(//input[@id='searchid'])")
	WebElement Schedulescreensearchfield;

	@FindBy(xpath = "(//input[@id='searchid'])")
	WebElement AuditeeCodeAndNameSearch;

	@FindBy(xpath = "(//li[text()='6633-CHENNAI'])")
	WebElement SelectAuditee;

	@FindBy(xpath = "(//*[contains(text(),'cb')]//following::tr[contains(., '6633 - CHENNAI')]/td[1])")
	WebElement SelectingBranch;

	@FindBy(xpath = "(//button[@id='SaveData'])")
	WebElement ScheduleSaveButtonClick;

	@FindBy(xpath = "(//a[text()='Audit Schedule Authorization'])")
	WebElement AuditScheduleAuthorizationClick;

	@FindBy(xpath = "(//*[contains(text(),'cb')]//following::tr[contains(., '6633 - CHENNAI')]/td[1])")
	WebElement SelectingBranchScheduleAuthorization;

	@FindBy(xpath = "(//*[@title=\"Select Team Leader for 6633\"])")
	WebElement Auditteamleadclick;

	@FindBy(xpath = "(//a[@title='Select Team Members for 6633'])")
	WebElement AuditteamMemberClick;

	@FindBy(xpath = "(//input[@id='1016CB'])")
	WebElement Teammemberselect;

	@FindBy(xpath = "(//button[text()='Add'])[2]")
	WebElement Teammemberaddbuttonclick;

	@FindBy(xpath = "(//input[@id='2001CB'])")
	WebElement Auditteamleaderselect;

	@FindBy(xpath = "(//a[@title='Select Team Members for 6633']//following::input[contains(@class,'fromDate hasDatepick')])[1]")
	WebElement Fromdate;

	@FindBy(xpath = "(//a[@title='Select Wednesday, Oct 25, 2023'])")
	WebElement FromDateSelect;
	
	

	public WebElement Teammemberaddbuttonclick() {
		return Teammemberaddbuttonclick;
	}

	public WebElement FromDateSelect() {
		return FromDateSelect;
	}

	public WebElement Auditteamleadclick() {
		return Auditteamleadclick;
	}

	public WebElement Auditteamleaderselect() {
		return Auditteamleaderselect;
	}

	public WebElement Fromdate() {
		return Fromdate;
	}

	public WebElement SelectingBranchScheduleAuthorization() {
		return SelectingBranchScheduleAuthorization;
	}

	public WebElement AuditScheduleAuthorizationClick() {
		return AuditScheduleAuthorizationClick;
	}

	public WebElement ScheduleSaveButtonClick() {
		return ScheduleSaveButtonClick;
	}

	public WebElement SelectingBranch() {
		return SelectingBranch;
	}

	public WebElement SelectAuditee() {
		return SelectAuditee;
	}

	public WebElement AuditeeCodeAndNameSearch() {
		return AuditeeCodeAndNameSearch;
	}

	public WebElement Schedulescreensearchfield() {
		return Schedulescreensearchfield;
	}

	public WebElement GenerateButtonClick() {
		return generateButtonClick;
	}

	public WebElement Auditschedulecircledropdown() {
		return Auditschedulecircledropdown;
	}

	public WebElement Auditscheduleclick() {
		return Auditscheduleclick;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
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

	public WebElement AuditteamMemberClick() {
		return AuditteamMemberClick;
	}

	public WebElement Teammemberselect() {
		return Teammemberselect;
	}

}
