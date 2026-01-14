package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RiskRatingPage extends PnbBaseClass {
	
	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Rating'])")
	WebElement Ratingmenu;
	
	@FindBy(xpath="(//a[text()='Risk Rating Process'])")
	WebElement Riskratingprocees;
	
	@FindBy(xpath="(//button[text()='Save & Proceed'])")
	WebElement Businessrisksave;
	
	@FindBy(xpath="(//button[@type='button'])[3]")
	WebElement Controlrisksave;
	
	@FindBy(xpath="(//button[@onclick='saveData();'])")
	WebElement Riskmatrixsave;
	
	public WebElement Riskmatrixsave() {
		return Riskmatrixsave;
	}

	public WebElement Controlrisksave() {
		return Controlrisksave;
	}

	public WebElement Businessrisksave() {
		return Businessrisksave;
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

	public WebElement Ratingmenu() {
		return Ratingmenu;
	}

	public WebElement Riskratingprocees() {
		return Riskratingprocees;
	}

}
