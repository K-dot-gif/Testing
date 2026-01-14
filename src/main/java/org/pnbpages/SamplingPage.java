package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SamplingPage extends PnbBaseClass {
	
	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//input[@id='branchsearch'])")
	WebElement CommencementSearch;
	
	@FindBy(xpath = "(//a[contains(text(), '6633-CHENNAI')])[1]")
	WebElement AuditeeSelect;
	
	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath="(//a[text()='Audit Execution'])")
	WebElement Auditexecutionclick;
	
	@FindBy(xpath="(//a[text()='Account Sampling'])")
	WebElement AccountSampling;
	
	@FindBy(xpath="(//button[@id='savebtn'])")
	WebElement AccountSamplingSaveButton;
	
	@FindBy(xpath="(//button[@id='clickAddMoreBtn'])")
	WebElement AddMoreAccountClick;
	
	@FindBy(xpath="(//td[text()='ODGEN']//following::input[contains(@type,'checkbox')])[1]")
	WebElement Checkboxclick;
	
	@FindBy(xpath="(//button[text()='Account Transfer'])[1]")
	WebElement AccountTransferClick;
	
	@FindBy(xpath="(//i[@class='fa fa-close'])[3]")
	WebElement AccountTransferPopupClose;

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement CommencementSearch() {
		return CommencementSearch;
	}

	public WebElement Auditexecutionclick() {
		return Auditexecutionclick;
	}

	public WebElement AccountSampling() {
		return AccountSampling;
	}

	public WebElement AccountSamplingSaveButton() {
		return AccountSamplingSaveButton;
	}

	public WebElement AddMoreAccountClick() {
		return AddMoreAccountClick;
	}

	public WebElement Checkboxclick() {
		return Checkboxclick;
	}

	public WebElement AccountTransferClick() {
		return AccountTransferClick;
	}

	public WebElement AccountTransferPopupClose() {
		return AccountTransferPopupClose;
	}
	
	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}
	
	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}
}
