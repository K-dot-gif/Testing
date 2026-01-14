package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BranchCompliancePage extends PnbBaseClass {

	@FindBy(xpath = "(//i[@class='fa fa-history fa-2x'])[2]")
	WebElement Moduleselectionscreen;
	
	@FindBy(xpath = "(//a[contains(text(), '8526-CHENNAI')])[1]")
	WebElement AuditeeSelect;

	@FindBy(xpath = "(//div[text()='Audit'])")
	WebElement AuditButtonclick;

	@FindBy(xpath = "(//a[text()='Compliance '])")
	WebElement BranchcompliacneCklisk;

	@FindBy(xpath = "(//a[text()='Branch Maker Compliance'])")
	WebElement BranchMaker;

	@FindBy(xpath = "(//a[text()='Branch Checker Compliance'])")
	WebElement BranchChecker;

	@FindBy(xpath = "(//input[@id='selectallpts'])")
	WebElement Branchselectalloption;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[1]")
	WebElement Compliancechecklist1;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[2]")
	WebElement Compliancechecklist2;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[3]")
	WebElement Compliancechecklist3;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[4]")
	WebElement Compliancechecklist4;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[5]")
	WebElement Compliancechecklist5;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[6]")
	WebElement Compliancechecklist6;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[7]")
	WebElement Compliancechecklist7;

	@FindBy(xpath = "(//textarea[@class='commtsbox textareaval'])[8]")
	WebElement Compliancechecklist8;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement BranchcompliancemakerSave;

	@FindBy(xpath = "(//a[text()='ZAO Maker Compliance'])")
	WebElement ZAOMaker;

	@FindBy(xpath = "(//a[text()='ZAO Checker Compliance'])")
	WebElement ZAOChecker;

	@FindBy(xpath = "(//a[text()='Recommendation '])")
	WebElement RecommendationClick;

	@FindBy(xpath = "(//a[text()='Recommendation for Report Closure'])")
	WebElement RecommendationMaker;

	@FindBy(xpath = "(//a[text()='Recommendation for Report Closure Authorization'])")
	WebElement RecommendationChecker;

	@FindBy(xpath = "(//a[text()='Report Closure'])")
	WebElement ReportClosure;

	@FindBy(xpath = "(//a[text()='Report Closure Maker'])")
	WebElement ReportClosureMaker;

	@FindBy(xpath = "(//a[text()='Report Closure Checker'])")
	WebElement ReportClosureChecker;

	@FindBy(xpath = "(//textarea[@class='textareaval'])")
	WebElement Recommendationmakerremarks;

	@FindBy(xpath = "(//button[text()='Save'])")
	WebElement Recommendationmakersavebutton;

	@FindBy(xpath = "(//button[text()='Accept'])")
	WebElement RecommendationcheckerAccept;

	@FindBy(xpath = "(//select[@id='zao'])")
	WebElement ZAOdropdown;

	@FindBy(xpath = "(//select[@id='circle'])")
	WebElement Circledropdown;

	@FindBy(xpath = "(//button[text()='Accept'])")
	WebElement ReportclosurecheckerSavebutton;
	
	@FindBy (xpath="(//input[@type='text'])")
	WebElement Branchsearch;
	
	
	
	
	
	
	
	
	

	public WebElement Branchsearch() {
		return Branchsearch;
	}

	public WebElement ReportclosurecheckerSavebutton() {
		return ReportclosurecheckerSavebutton;
	}

	public WebElement ZAOdropdown() {
		return ZAOdropdown;
	}

	public WebElement Circledropdown() {
		return Circledropdown;
	}

	public WebElement Recommendationmakerremarks() {
		return Recommendationmakerremarks;
	}

	public WebElement Recommendationmakersavebutton() {
		return Recommendationmakersavebutton;
	}

	public WebElement RecommendationcheckerAccept() {
		return RecommendationcheckerAccept;
	}

	public WebElement RecommendationClick() {
		return RecommendationClick;
	}

	public WebElement RecommendationMaker() {
		return RecommendationMaker;
	}

	public WebElement RecommendationChecker() {
		return RecommendationChecker;
	}

	public WebElement ReportClosure() {
		return ReportClosure;
	}

	public WebElement ReportClosureMaker() {
		return ReportClosureMaker;
	}

	public WebElement ReportClosureChecker() {
		return ReportClosureChecker;
	}

	public WebElement AuditeeSelect() {
		return AuditeeSelect;
	}

	public WebElement ZAOMaker() {
		return ZAOMaker;
	}

	public WebElement ZAOChecker() {
		return ZAOChecker;
	}

	public WebElement BranchcompliancemakerSave() {
		return BranchcompliancemakerSave;
	}

	public WebElement Moduleselectionscreen() {
		return Moduleselectionscreen;
	}

	public WebElement AuditButtonclick() {
		return AuditButtonclick;
	}

	public WebElement BranchcompliacneCklisk() {
		return BranchcompliacneCklisk;
	}

	public WebElement BranchMaker() {
		return BranchMaker;
	}

	public WebElement BranchChecker() {
		return BranchChecker;
	}

	public WebElement Branchselectalloption() {
		return Branchselectalloption;
	}

	public WebElement Compliancetextarea1() {
		return Compliancechecklist1;
	}

	public WebElement Compliancechecklist2() {
		return Compliancechecklist2;
	}

	public WebElement Compliancechecklist3() {
		return Compliancechecklist3;
	}

	public WebElement Compliancechecklist4() {
		return Compliancechecklist4;
	}

	public WebElement Compliancechecklist5() {
		return Compliancechecklist5;
	}

	public WebElement Compliancechecklist6() {
		return Compliancechecklist6;
	}

	public WebElement Compliancechecklist7() {
		return Compliancechecklist7;
	}

	public WebElement Compliancechecklist8() {
		return Compliancechecklist8;
	}
}
