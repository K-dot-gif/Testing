package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DraftRiskRatingPage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;

	@FindBy(xpath = "(//a[contains(text(), '1615-CHENNIA')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Risk Rating'])")
	WebElement RatingClick;

	@FindBy(xpath = "(//a[text()='Draft Risk Rating Process'])")
	WebElement Draftriskclick;

	@FindBy(xpath = "(//div[@class='menuname'])[5]")
	WebElement draftscreen;

	@FindBy(xpath = "(//button[text()='Save & Proceed'])")
	WebElement Saveandproceedbutton;

	@FindBy(xpath = "(//select[@id='trdAwdMark111'])")
	WebElement Draftdrop1;

	@FindBy(xpath = "(//select[@id='trdAwdMark112'])")
	WebElement Draftdrop2;

	@FindBy(xpath = "(//select[@id='trdAwdMark113'])")
	WebElement Draftdrop3;

	@FindBy(xpath = "(//select[@id='trdAwdMark114'])")
	WebElement Draftdrop4;

	@FindBy(xpath = "(//select[@id='trdAwdMark115'])")
	WebElement Draftdrop5;

	@FindBy(xpath = "(//select[@id='trdAwdMark116'])")
	WebElement Draftdrop6;

	@FindBy(xpath = "(//select[@id='trdAwdMark117'])")
	WebElement Draftdrop7;

	@FindBy(xpath = "(//select[@id='trdAwdMark118'])")
	WebElement Draftdrop8;

	@FindBy(xpath = "(//select[@id='trdAwdMark1110'])")
	WebElement Draftdrop9;

	@FindBy(xpath = "(//select[@id='trdAwdMark1111'])")
	WebElement Draftdrop10;

	@FindBy(xpath = "(//select[@id='trdAwdMark1112'])")
	WebElement Draftdrop11;

	@FindBy(xpath = "(//select[@id='trdAwdMark1113'])")
	WebElement Draftdrop12;

	@FindBy(xpath = "(//select[@id='trdAwdMark1114'])")
	WebElement Draftdrop13;

	@FindBy(xpath = "(//select[@id='trdAwdMark1115'])")
	WebElement Draftdrop14;

	@FindBy(xpath = "(//select[@id='trdAwdMark1116'])")
	WebElement Draftdrop15;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark144'])")
	WebElement Draftdrop16;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark152'])")
	WebElement Draftdrop17;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark153'])")
	WebElement Draftdrop18;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark163'])")
	WebElement Draftdrop19;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark241'])")
	WebElement Draftdrop20;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark242'])")
	WebElement Draftdrop21;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark243'])")
	WebElement Draftdrop22;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark361'])")
	WebElement Draftdrop23;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark371'])")
	WebElement Draftdrop24;
	
	@FindBy(xpath = "(//select[@id='trdAwdMark3101'])")
	WebElement Draftdrop25;
	
	@FindBy(xpath="(//button[@id='showHideId'])")
	WebElement Draftshowall;
	
	@FindBy(xpath="(//button[text()='Save'])")
	WebElement Controlrisksave;
	
	public WebElement Draftdrop16() {
		return Draftdrop16;
	}

	public WebElement Draftdrop17() {
		return Draftdrop17;
	}

	public WebElement Draftdrop18() {
		return Draftdrop18;
	}

	public WebElement Draftdrop19() {
		return Draftdrop19;
	}

	public WebElement Draftdrop20() {
		return Draftdrop20;
	}

	public WebElement Draftdrop21() {
		return Draftdrop21;
	}

	public WebElement Draftdrop22() {
		return Draftdrop22;
	}

	public WebElement Draftdrop23() {
		return Draftdrop23;
	}

	public WebElement Draftdrop24() {
		return Draftdrop24;
	}

	public WebElement Draftdrop25() {
		return Draftdrop25;
	}

	public WebElement Controlrisksave() {
		return Controlrisksave;
	}

	public WebElement Draftshowall() {
		return Draftshowall;
	}
	
	public WebElement Draftdrop1() {
		return Draftdrop1;
	}

	public WebElement Draftdrop2() {
		return Draftdrop2;
	}

	public WebElement Draftdrop3() {
		return Draftdrop3;
	}

	public WebElement Draftdrop4() {
		return Draftdrop4;
	}

	public WebElement Draftdrop5() {
		return Draftdrop5;
	}

	public WebElement Draftdrop6() {
		return Draftdrop6;
	}

	public WebElement Draftdrop7() {
		return Draftdrop7;
	}

	public WebElement Draftdrop8() {
		return Draftdrop8;
	}

	public WebElement Draftdrop9() {
		return Draftdrop9;
	}

	public WebElement Draftdrop10() {
		return Draftdrop10;
	}

	public WebElement Draftdrop11() {
		return Draftdrop11;
	}

	public WebElement Draftdrop12() {
		return Draftdrop12;
	}

	public WebElement Draftdrop13() {
		return Draftdrop13;
	}

	public WebElement Draftdrop14() {
		return Draftdrop14;
	}

	public WebElement Draftdrop15() {
		return Draftdrop15;
	}

	public WebElement Saveandproceedbutton() {
		return Saveandproceedbutton;
	}

	public WebElement Draftscreen() {
		return draftscreen;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement RatingClick() {
		return RatingClick;
	}

	public WebElement Draftriskclick() {
		return Draftriskclick;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}
}
