package org.PNB;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.overallreport.OverallReport;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PnbBaseClass extends OverallReport {

	private static final String FileUtils = null;

	public static WebDriver driver;

	public static WebDriverWait wait;
	
	public static Actions action;
	
	public static WebDriver iframe;

	public static JavascriptExecutor executor;

	public static WebDriverWait w;
	
	public static WebDriverWait H;

	public void initialize(String... args) throws IOException {

		if (ConstantClass.browser.equals("chrome")) {

//			System.setProperty("webdriver.chrome.driver",
//					"C:\\selenium automation 1\\PNBProject\\src\\main\\resources\\resources\\driver\\chromedriver.exe");
			
			WebDriverManager.chromedriver().setup();
			
			DesiredCapabilities handlessl = DesiredCapabilities.chrome();
			
			handlessl.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			
			handlessl.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
			
			ChromeOptions Choption = new ChromeOptions();
			
			Choption.merge(handlessl);
			
			driver = new ChromeDriver(Choption);

			// execute in chrome driver

			action = new Actions(driver);

		} else if (ConstantClass.browser.equals("firefox")) {
			driver = new FirefoxDriver();
			// firefox code
		} else if (ConstantClass.browser.equals("IE")) {
			// IE code
		}

		driver.manage().window().maximize();

		driver.manage().deleteAllCookies();

		// driver.get(Constant.url);
		driver.navigate().to(ConstantClass.url);

		w = new WebDriverWait(driver, 20);

		executor = (JavascriptExecutor) driver;
	}

	public void TakeSnap(String name) throws IOException {

		TakesScreenshot tK = (TakesScreenshot) driver;
		File src = tK.getScreenshotAs(OutputType.FILE);
		File des = new File(".//ScreenShot//" + name + ".png");
		org.apache.commons.io.FileUtils.copyFile(src, des);
	}
	
	public  void frameSwitch(WebElement element) {
		
		WebDriver iframe = driver.switchTo().frame(element);
			
	}
	
	public void Windowswitch(WebDriver webDriver) {
		
		Set<String> windowHandle = driver.getWindowHandles();
		System.out.println(windowHandle);
		List<String> list= new ArrayList<String>(windowHandle);

	}
	
	
	
	

	/*
	 * 
	 * public void Validlogin(){
	 * 
	 * 
	 * LoginTestcase loginpage = PageFactory.initElements(driver,
	 * LoginTestcase.class);
	 * 
	 * loginpage.setUserName(Constant.username);
	 * 
	 * loginpage.setPassword(Constant.password);
	 * 
	 * test.info("Testing Using provided User Name and password");
	 * 
	 * loginpage.clickLogin().click(); try {
	 * 
	 * driver.switchTo().alert().accept();
	 * 
	 * }catch (Exception e) { System.out.println("User Already logged in"); }
	 * 
	 * try {
	 * 
	 * String a= loginpage.LoginHomepageTitle();
	 * 
	 * if (a.contains("Login")) {
	 * 
	 * System.out.println("Result in page "+a);
	 * 
	 * System.out.println("User logged in Sucessfully");
	 * 
	 * test.info("User Logged IN sucessfully");
	 * 
	 * 
	 * }else {
	 * 
	 * System.out.println("Result in page :"+a);
	 * 
	 * test.info("User Failed to login");
	 * 
	 * 
	 * }
	 * 
	 * 
	 * 
	 * }catch (Exception e) { test.warning("Test case fail");
	 * System.out.println("Error in pop up"); } }
	 * 
	 */

}
