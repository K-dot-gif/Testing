package org.pnb.testcases;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class demoClass {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\selenium automation 1\\PNBProject\\src\\main\\resources\\resources\\driver\\chromedriver.exe");
		WebDriver drive=new ChromeDriver();	
		drive.manage().window().maximize();
		drive.get("http://192.9.200.20:8081/PNB_CLPC/userhome.htm");
		drive.findElement(By.id("userid")).sendKeys("0058627");
		drive.findElement(By.id("passwd")).sendKeys("1234");
		drive.findElement(By.xpath("(//button[text()='Login'])")).click();
		try {
			drive.switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("user logged in");
		}
		drive.findElement(By.xpath("(//div[@title='Click to select Risk Based Internal Audit '])")).click();
		Thread.sleep(3000);
		drive.findElement(By.xpath("(//input[@type='text'])")).sendKeys("77428");
		Thread.sleep(2000);
		drive.findElement(By.xpath("(//a[text()='77428-TEST'])")).click();
		Thread.sleep(1000);
		drive.findElement(By.xpath("(//div[text()='Audit'])")).click();
		Thread.sleep(1000);
		drive.findElement(By.xpath("(//a[text()='Datasheets'])")).click();
		Thread.sleep(1000);
		drive.findElement(By.xpath("(//a[text()=' Data Sheet Entry'])")).click();
		Thread.sleep(1000);
		drive.findElement(By.xpath("(//a[text()='    12.Risk mitigation plan'])")).click();
		Thread.sleep(1000);
		WebElement Datasheet12 = drive.findElement(By.xpath("(//iframe[@id='div-content-100012'])"));
		drive.switchTo().frame(Datasheet12);
		ArrayList<Integer> namelist=new ArrayList<Integer>();
		List<WebElement> findElements = drive.findElements(By.xpath("(//select[@class='DROPDOWN '])"));
		int size = findElements.size();
		WebElement findElements2 = drive.findElement(By.xpath("(//select[@class='DROPDOWN '])"));
		System.out.println(size);
		Select dropdown=new Select(findElements2);
		System.out.println(dropdown);
			if (size>0) {
				for (WebElement webElement : findElements) {
					namelist.contains(dropdown);
				}
				dropdown.selectByVisibleText("YES");
				
			} else {
				System.out.println("Statement end");
			}
	}
}
