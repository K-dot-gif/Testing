package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WrapupPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Execution'])")
	WebElement Auditexecution;

	@FindBy(xpath = "(//a[text()='Audit Wrapup'])")
	WebElement AuditWrapup;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement Wrapupsavebutton;
	
	@FindBy(xpath = "(//input[@type='text'])")
	WebElement Auditeesearch;
	

	public WebElement Auditeesearch() {
		return Auditeesearch;
	}

	public WebElement Wrapupsavebutton() {
		return Wrapupsavebutton;
	}

	public WebElement AuditWrapup() {
		return AuditWrapup;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement Auditexecution() {
		return Auditexecution;
	}
}
