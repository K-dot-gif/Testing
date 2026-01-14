package org.pnb.reports;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StatusReport {
	
	WebDriver driver;
	
	@BeforeTest
	private void launch() {
		
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		
		driver.get("http://192.9.200.20:8484/OGB/reports/OverallStatusDynamicReportView?optId=618&menuOptId=618");

	}
	
	
	
	
	
	
	@Test
	private void PDFreader() throws IOException {

		URL url = new URL("javascript:openNewWindow(\"reports/OverallStatusDynamicReportView?optId=618&menuOptId=618\",\"Overall Status Report\")");
		
		InputStream ip = url.openStream();
		
		BufferedInputStream bf = new BufferedInputStream(ip);
		
		PDDocument document = null;
		
		
		document = PDDocument.load(bf);
		
		String pdfContent = new PDFTextStripper().getText(document);
		
		System.out.println(pdfContent);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
	