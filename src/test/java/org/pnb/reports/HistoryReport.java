package org.pnb.reports;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.PNB.ConstantClass;
import org.Reportpages.HistoryRepotPages;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;
import ReadFromExcel.ReadFromExcel;
import net.bytebuddy.asm.Advice.Return;

public class HistoryReport extends HistoryRepotPages {

	ReadFromExcel Account = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	@Test(priority = 0)
	private void checkHistoryReport() throws InterruptedException, IOException {
		test = extent.createTest("History report check for all the reports");
		test.createNode("Observation reports checking under Histoy report");
		initialize();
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
		HistoryRepotPages history = PageFactory.initElements(driver, HistoryRepotPages.class);

		w.until(ExpectedConditions.visibilityOf(history.Moduleselection()));
		action.moveToElement(history.Moduleselection()).click().build().perform();

		w.until(ExpectedConditions.visibilityOf(history.HistoryReport()));
		action.moveToElement(history.HistoryReport()).click().build().perform();

		Thread.sleep(2000);

		w.until(ExpectedConditions.visibilityOf(history.FinalAuditReport()));
		action.moveToElement(history.FinalAuditReport()).click().build().perform(); 

		WebElement branchesList = w.until(ExpectedConditions.visibilityOf(history.BranchCode()));

		WebElement Date = w.until(ExpectedConditions.visibilityOf(history.AuditDate()));

		Select D = new Select(Date);

		List<WebElement> options2 = D.getOptions();

		Select S = new Select(branchesList);

		List<WebElement> options = S.getOptions();

		for (int i = 1; i <= options.size(); i++) {
		
			S.selectByIndex(i);
			
			for (int j = 1; j <= options2.size(); j++) {

				D.selectByIndex(j);
				
				w.until(ExpectedConditions.visibilityOf(history.Generatebutton()));

				action.moveToElement(history.Generatebutton()).click().build().perform();
				
				Set<String> windowHandles = driver.getWindowHandles();
				
				List<String> list=new ArrayList<String>(windowHandles);
				
				Thread.sleep(3000);
				
				String pageSource = driver.switchTo().window(list.get(1)).getPageSource();
				
				System.out.println("Second index window title="+pageSource);
				
				if (!pageSource.isEmpty()) {
					
					driver.switchTo().window(list.get(1)).close();
				}
				else {
					
					pageSource.isEmpty();
					
					driver.switchTo().window(list.get(1)).close();
					
					System.out.println("Report source not found");
				}
//				Thread.sleep(1000);
				
				driver.switchTo().window(list.get(0));
				
//				Thread.sleep(1000);
			}
			continue;
		}
	}
}
