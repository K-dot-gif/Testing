package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ObservationAuthorizationPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Audit Execution'])")
	WebElement Auditexecution;

	@FindBy(xpath = "(//a[text()='Audit Observation - Authorization'])")
	WebElement ObservationAuthorization;

	@FindBy(xpath = "(//select[@id='authType'])")
	WebElement Filtertype;

	@FindBy(xpath = "(//input[@id='areaall'])")
	WebElement Areawiseselectallbutton;

	@FindBy(xpath = "(//button[@id='prodproc'])")
	WebElement AuthorizationProceedbutton;

	@FindBy(xpath = "(//input[@id='selectallpts'])")
	WebElement AuthorizationSelectAllbutton;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement AuthorizationSaveallbutton;
	
	@FindBy(xpath="(//select[@id='circle'])")
	WebElement circleselect;

	public WebElement Circleselect() {
		return circleselect;
	}

	public WebElement Filtertype() {
		return Filtertype;
	}

	public WebElement Areawiseselectallbutton() {
		return Areawiseselectallbutton;
	}

	public WebElement AuthorizationProceedbutton() {
		return AuthorizationProceedbutton;
	}

	public WebElement AuthorizationSelectAllbutton() {
		return AuthorizationSelectAllbutton;
	}

	public WebElement AuthorizationSaveallbutton() {
		return AuthorizationSaveallbutton;
	}

	public WebElement Auditexecution() {
		return Auditexecution;
	}

	public WebElement ObservationAuthorization() {
		return ObservationAuthorization;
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
