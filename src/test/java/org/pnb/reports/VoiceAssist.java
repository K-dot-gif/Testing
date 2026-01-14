package org.pnb.reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromeDriverManager;

public class VoiceAssist {
	
	public static WebDriver D;
	
	@Test(priority=0)
	private void VoinceAssistant() {
		
		D = WebDriverManager(ChromeDriverManager.chromedriver().getInstance());
		
	}

	private WebDriver WebDriverManager(WebDriverManager instance) {
		
		D.switchTo();
		
		
		
		
		return null;
	}
}
