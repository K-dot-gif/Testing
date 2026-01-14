package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReportReleasepage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Report Release'])[1]")
	WebElement Reportrelease;

	@FindBy(xpath = "(//a[text()='Report Release'])[2]")
	WebElement Reportrelease1;

	@FindBy(xpath = "(//button[@type='button'])")
	WebElement Reportreleasesave;

	public WebElement Reportreleasesave() {
		return Reportreleasesave;
	}

	public WebElement Reportrelease() {
		return Reportrelease;
	}

	public WebElement Reportrelease1() {
		return Reportrelease1;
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
