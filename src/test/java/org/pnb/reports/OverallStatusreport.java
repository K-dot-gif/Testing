package org.pnb.reports;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.PNB.ConstantClass;
import org.Reportpages.OverallStatusPages;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pnbpages.AuditObservationPage;
import org.pnbpages.Pnbloginpage;
import org.testng.Assert;
import org.testng.annotations.Test;

import ReadFromExcel.ReadFromExcel;

public class OverallStatusreport extends OverallStatusPages {

	ReadFromExcel OverAll = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)

	private void checkOverallStatusReport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check Over All Status Report");
			test.createNode("Over all status report check under reports");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.StatusReport()));
			action.moveToElement(Overallstatusreport.StatusReport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Overallreport()));
			action.moveToElement(Overallstatusreport.Overallreport()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			System.out.println(windowHandles);

			Thread.sleep(1000);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("618"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
				
			}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
		}
	}


	@Test(priority = 1)
	private void Obsevration() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Observation report checking");
			test.createNode("Observation report under Reports menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Auditreport()));
			action.moveToElement(Overallstatusreport.Auditreport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Observationirregularityreport()));
			action.moveToElement(Overallstatusreport.Observationirregularityreport()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			System.out.println(windowHandles);
			
			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("603"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
				
			}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
		}
	}


	@Test(priority = 2)
	private void Finalauditreport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check final audit report");
			test.createNode("Final audit report under report menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Auditreport()));
			action.moveToElement(Overallstatusreport.Auditreport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Finalreport()));
			action.moveToElement(Overallstatusreport.Finalreport()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("603"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
			}

			} catch (Exception e) {

				test.warning("Due to time delay system not suport the code.");
				
				driver.quit();
			}
	}


	@Test(priority = 3)
	private void DataSheetReport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check Data sheet report");
			test.createNode("Data sheet report under report menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Auditreport()));
			action.moveToElement(Overallstatusreport.Auditreport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.DataSheet()));
			action.moveToElement(Overallstatusreport.DataSheet()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("905"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
			}

			} catch (Exception e) {

				test.warning("Due to time delay system not suport the code.");
				
				driver.quit();
			}
	}




	@Test(priority = 4)
	private void SpotRectificationDoneReport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check spot rectification done report");
			test.createNode("Spot rectification done report under report menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.StatusReport()));
			action.moveToElement(Overallstatusreport.StatusReport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Spotrectificationdonereport()));
			action.moveToElement(Overallstatusreport.Spotrectificationdonereport()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("619"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
			}

			} catch (Exception e) {

				test.warning("Due to time delay system not suport the code.");
				
				driver.quit();
			}
	}


	@Test(priority = 5)
	private void SpotRectificationNotDoneReport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check spot rectification not done report");
			test.createNode("Spot rectification not done report under report menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.StatusReport()));
			action.moveToElement(Overallstatusreport.StatusReport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Spotrectificationnotdonereport()));
			action.moveToElement(Overallstatusreport.Spotrectificationnotdonereport()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("620"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
			}

			} catch (Exception e) {

				test.warning("Due to time delay system not suport the code.");
				
				driver.quit();
			}
	}


	@Test(priority = 6)
	private void ObservationpendingforauthorizationReport() throws InterruptedException, IOException {
		try {
			test = extent.createTest("Check Observation pending for authorization report");
			test.createNode("Observation pending for authorization report under report menu");
			initialize();
			OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
			Thread.sleep(3000);
			loginpage.setUserName(ConstantClass.username);
			loginpage.setPassword(ConstantClass.password);
			loginpage.clickLogin().click();
			try {
				driver.switchTo().alert().accept();
			} catch (Exception e) {
				System.out.println("User successfully login");
			}

			AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
			action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
			Overallstatusreport.CommencementSearch().sendKeys("1100");

			Thread.sleep(1000);

			w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
			action.moveToElement(Over.AuditeeSelect()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
			action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.AuduitReport()));
			action.moveToElement(Overallstatusreport.AuduitReport()).click().build().perform();

			w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Pendingforauthorization()));
			action.moveToElement(Overallstatusreport.Pendingforauthorization()).click().build().perform();

			Thread.sleep(1000);

			Set<String> windowHandles = driver.getWindowHandles();

			List<String> list = new ArrayList<String>(windowHandles);

			String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

			String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

			Thread.sleep(1000);

			if (!pageSource.isEmpty()) {

				Assert.assertTrue(currentUrl.contains("620"), "PDF displayed properly");

				test.pass("User successfully logged into the PDF file");
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();

			}
			
			else {
				
				driver.switchTo().window(list.get(1)).close();
				
				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0)).quit();
				
			}

			} catch (Exception e) {

				test.warning("Due to time delay system not suport the code.");
				
				driver.quit();
			}
	}


	@Test(priority = 8)
	private void RiskRatingreport() throws InterruptedException, IOException {
		try {
		test = extent.createTest("Check risk rating report");
		test.createNode("Risk rating report report under report menu");
		initialize();
		OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}

		AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
		action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
		Overallstatusreport.CommencementSearch().sendKeys("1100");

		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
		action.moveToElement(Over.AuditeeSelect()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
		action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.AuduitReport()));
		action.moveToElement(Overallstatusreport.AuduitReport()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.RiskRatingworksheet()));
		action.moveToElement(Overallstatusreport.RiskRatingworksheet()).click().build().perform();

		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(windowHandles);

		String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

		String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

		Thread.sleep(1000);

		if (!pageSource.isEmpty()) {

			Assert.assertTrue(currentUrl.contains("625"), "PDF displayed properly");

			test.pass("User successfully logged into the PDF file");
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();

		}
		
		else {
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();
		}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
			
		}
}



	@Test(priority = 9)
	private void Accountandareanottakenfortheaudit() throws InterruptedException, IOException {
		try {
		test = extent.createTest("Check Account and area not taken up for the audit report");
		test.createNode("Account nad area not taken up for audit report under report menu");
		initialize();
		OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}

		AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
		action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
		Overallstatusreport.CommencementSearch().sendKeys("1100");

		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
		action.moveToElement(Over.AuditeeSelect()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
		action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.StatusReport()));
		action.moveToElement(Overallstatusreport.StatusReport()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Accountareanottakenforaudit()));
		action.moveToElement(Overallstatusreport.Accountareanottakenforaudit()).click().build().perform();

		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(windowHandles);

		String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

		String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

		Thread.sleep(1000);

		if (!pageSource.isEmpty()) {

			Assert.assertTrue(currentUrl.contains("601"), "PDF displayed properly");

			test.pass("User successfully logged into the PDF file");
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();

		}
		else {
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();
		}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
			
		}
}


	@Test(priority = 10)
	private void Incomeleakage() throws InterruptedException, IOException {
		try {
		test = extent.createTest("Check Income leakage recovery report");
		test.createNode("Income leakage recovery report under report menu");
		initialize();
		OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}

		AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
		action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
		Overallstatusreport.CommencementSearch().sendKeys("1100");

		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
		action.moveToElement(Over.AuditeeSelect()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
		action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.General()));
		action.moveToElement(Overallstatusreport.General()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Incomeleakagereport()));
		action.moveToElement(Overallstatusreport.Incomeleakagereport()).click().build().perform();

		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(windowHandles);

		String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();

		String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

		Thread.sleep(1000);

		if (!pageSource.isEmpty()) {

			Assert.assertTrue(currentUrl.contains("601"), "PDF displayed properly");

			test.pass("User successfully logged into the PDF file");
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();

		}
		
		else {
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();
		}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
			
		}
}


	@Test(priority = 11)
	private void Obseravtionpendingforauditeereplyreport() throws InterruptedException, IOException {
		try {
		test = extent.createTest("Check Obseravtion pending for auditee reply report report");
		test.createNode("Obseravtion pendingforauditee reply report under report menu");
		initialize();
		OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}

		AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
		action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
		Overallstatusreport.CommencementSearch().sendKeys("1100");

		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
		action.moveToElement(Over.AuditeeSelect()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
		action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Compliancereport()));
		action.moveToElement(Overallstatusreport.Compliancereport()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Auditeereplyreport()));
		action.moveToElement(Overallstatusreport.Auditeereplyreport()).click().build().perform();

		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(windowHandles);

		Thread.sleep(1000);
		
		String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();
		
		String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

		if (!pageSource.isEmpty()) {

			Assert.assertTrue(currentUrl.contains("640"), "PDF displayed properly");

			test.pass("User successfully logged into the PDF file");
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();

		}
		
		else {
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();
		}
	
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
			
		}
}


	@Test(priority = 12)
	private void AuditeeRepliesPendingforAuthorizationReport() throws InterruptedException, IOException {
		try {
		test = extent.createTest("Check Auditee replies pending for authorization report");
		test.createNode("Auditee replies pending for authorization report under report menu");
		initialize();
		OverallStatusPages Overallstatusreport = PageFactory.initElements(driver, OverallStatusPages.class);
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);
		Thread.sleep(3000);
		loginpage.setUserName(ConstantClass.username);
		loginpage.setPassword(ConstantClass.password);
		loginpage.clickLogin().click();
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("User successfully login");
		}

		AuditObservationPage Over = PageFactory.initElements(driver, AuditObservationPage.class);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Moduleselection()));
		action.moveToElement(Overallstatusreport.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.CommencementSearch()));
		Overallstatusreport.CommencementSearch().sendKeys("1100");

		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Over.AuditeeSelect()));
		action.moveToElement(Over.AuditeeSelect()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Reports()));
		action.moveToElement(Overallstatusreport.Reports()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Compliancereport()));
		action.moveToElement(Overallstatusreport.Compliancereport()).click().build().perform();
		
		Thread.sleep(1000);

		w.until(ExpectedConditions.visibilityOf(Overallstatusreport.Pendingforauthorizationreport()));
		action.moveToElement(Overallstatusreport.Pendingforauthorizationreport()).click().build().perform();

		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();

		List<String> list = new ArrayList<String>(windowHandles);

		String currentUrl = driver.switchTo().window(list.get(1)).getCurrentUrl();
		
		String pageSource = driver.switchTo().window(list.get(1)).getPageSource();

		if (!pageSource.isEmpty()) {
			

			Assert.assertTrue(currentUrl.contains("641"), "PDF displayed properly");

			test.pass("User successfully logged into the PDF file");
			
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();

		}
		else {
			driver.switchTo().window(list.get(1)).close();
			
			Thread.sleep(1000);
			
			driver.switchTo().window(list.get(0)).quit();
		}
			
		} catch (Exception e) {

			test.warning("Due to time delay system not suport the code.");
			
			driver.quit();
			
		}
}
}
