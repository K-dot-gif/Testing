package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ExitMeetingPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Execution'])")
	WebElement AuditExecution;

	@FindBy(xpath = "(//a[text()='Exit Meeting'])")
	WebElement Exitmeetingclick;

	@FindBy(xpath = "(//td[@class='lblvalue scrData']//following::textarea[@name='branchComments'])")
	WebElement Exitmeetingtextfield;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement exitmeetingsave;

	@FindBy(xpath = "(//a[text()='Rating'])")
	WebElement Riskclick;

	@FindBy(xpath = "(//a[text()='Audit Mandays Updation'])")
	WebElement Mandayssave;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement Auditmandayssavebuttonclick;

	public WebElement Auditmandayssavebuttonclick() {
		return Auditmandayssavebuttonclick;
	}

	public WebElement Riskclick() {
		return Riskclick;
	}

	public WebElement Mandayssave() {
		return Mandayssave;
	}

	public WebElement Exitmeetingtextfield() {
		return Exitmeetingtextfield;
	}

	public WebElement Exitmeetingsave() {
		return exitmeetingsave;
	}

	public WebElement AuditExecution() {
		return AuditExecution;
	}

	public WebElement Exitmeetingclick() {
		return Exitmeetingclick;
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

}
