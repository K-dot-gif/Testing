package org.pnb.testcases;

import org.PNB.ConstantClass;
import org.PNB.PnbBaseClass;
import org.openqa.selenium.support.PageFactory;
import org.pnbpages.Pnbloginpage;
import org.testng.annotations.Test;

public class Pnblogin extends PnbBaseClass {

	@Test(priority = 0)
	public void ValidatePassword() throws Exception {

		test = extent.createTest("Testing Login Functionality");
		try {

			initialize();

			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

			loginpage.setUserName(ConstantClass.username);

			test.info("Testing with ValidatePassword");

			loginpage.clickLogin().click();

			System.out.println("Entered catch block");

			try {

				String Error = loginpage.PasswordErrorMessage();

				System.out.println("PRinted Message :" + Error);

				if (Error.equals("Password is required !")) {
					System.out.println("TC Pass");
					test.pass("Test case pass error message Shown by the Functionlity");

				} else {
					System.out.println("Testcase fail");
					test.fail("Test case fail");

				}

			} catch (Exception e) {

				System.out.println("TC :Error");
				test.warning("Error in coding");

			}
			driver.quit();
		} catch (Exception e) {
			test.warning("Test Case Fail Error in Updating Scenario, Due to Time Delay or Functionlity Failure");

			driver.quit();
		}

	}

	@Test(priority = 1)
	public void ValidateUserName() throws Exception {

		test = extent.createTest("Testing Login Functionality");
		try {
			initialize();

			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

			loginpage.setPassword(ConstantClass.password);

			test.info("Testing with ValidateUserName");

			loginpage.clickLogin().click();

			try {
				System.out.println("Entered catch block");

				String Error = loginpage.UserIdErrorMessage();

				System.out.println("PRinted Message :" + Error);

				if (Error.equals("User Id is mandatory !")) {
					System.out.println("TC Pass");
					test.pass("Test case pass error message Shown by the Functionlity");

				} else {
					System.out.println("Testcase fail");
					test.fail("Test case fail");

				}

				driver.quit();
			} catch (Exception e) {

				System.out.println("TC :Error");
				test.warning("Error in coding");

			}
		} catch (Exception e) {
			test.warning("Test Case Fail Error in Updating Scenario, Due to Time Delay or Functionlity Failure");

			driver.quit();
		}

	}

	@Test(priority = 2)
	public void ValidateinvalidUserName() throws Exception {

		test = extent.createTest("Testing Login Functionality");
		try {
			initialize();

			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

			loginpage.setUserName("NCSPASS");

			loginpage.setPassword(ConstantClass.password);

			test.info("Testing with ValidateinvalidUserName");

			loginpage.clickLogin().click();

			try {
				System.out.println("Entered catch block");

				String Error = loginpage.invalidUsernameErrorMessage();

				System.out.println("PRinted Message :" + Error);

				if (Error.contains("login.invalid.login")) {
					System.out.println("TC Pass");
					test.pass("Test case pass error message Shown by the Functionlity");

				} else {
					System.out.println("Testcase fail");
					test.fail("Test case fail");

				}

				driver.quit();
			} catch (Exception e) {

				System.out.println("TC :Error");
				test.warning("Error in coding");

			}
		} catch (Exception e) {
			test.warning("Test Case Fail Error in Updating Scenario, Due to Time Delay or Functionlity Failure");

			driver.quit();
		}

	}

	@Test(priority = 3)
	public void ValidateinvalidPassword() throws Exception {

		test = extent.createTest("Testing Login Functionality");
		try {
			initialize();

			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

			loginpage.setUserName(ConstantClass.username);

			loginpage.setPassword("123456");

			test.info("Testing with ValidateinvalidPassword");

			loginpage.clickLogin().click();

			try {
				System.out.println("Entered catch block");

				String Error = loginpage.invalidPasswordErrorMessage();

				System.out.println("PRinted Message :" + Error);

				if (Error.equals(
						"Unable to login, please verify that your username and password is correct. If the problem continues,please contact your System Administrator.")) {
					System.out.println("TC Pass");
					test.pass("Test case pass error message Shown by the Functionlity");

				} else {
					System.out.println("Testcase fail");
					test.fail("Test case fail");

				}

				driver.quit();
			} catch (Exception e) {

				System.out.println("TC :Error");
				test.warning("Error in coding");

			}
		} catch (Exception e) {
			test.warning("Test Case Fail Error in Updating Scenario, Due to Time Delay or Functionlity Failure");

			driver.quit();
		}

	}

	@Test(priority = 4)
	public void loginValidCretential() throws Exception {

		test = extent.createTest("Testing Login Functionality");
		try {
			initialize();

			// driver.get("https:// www.gmail.com");
			Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

			loginpage.setUserName(ConstantClass.username);

			loginpage.setPassword(ConstantClass.password);

			test.info("Testing Using provided User Name and password");

			loginpage.clickLogin().click();
			try {

				driver.switchTo().alert().accept();

			} catch (Exception e) {
				System.out.println("User Already logged in");
			}

			String a = loginpage.LoginHomepageTitle();
			System.out.println("Output :" + a);

			if (a.contains("Login")) {

				System.out.println("Result in page " + a);

				System.out.println("User logged in Sucessfully");

				test.info("User Logged IN sucessfully");

				test.pass("Test case pass");

			} else {

				System.out.println("Result in page :" + a);

				test.info("User Failed to login");

				test.fail("Test case fail");
			}

			executor.executeScript("arguments[0].click();", (loginpage.clickLogout()));

			driver.quit();

		} catch (Exception e) {
			test.warning("Test Case Fail Error in Updating Scenario, Due to Time Delay or Functionlity Failure");

			driver.quit();
		}

	}

	/// ----------------------------------------------------------------------

	@Test(priority = 5)
	public void login() throws Exception {

		initialize();

		// driver.get("https:// www.gmail.com");
		Pnbloginpage loginpage = PageFactory.initElements(driver, Pnbloginpage.class);

		loginpage.setUserName(ConstantClass.username);

		loginpage.setPassword(ConstantClass.password);

		loginpage.clickLogin().click();
		try {

			driver.switchTo().alert().accept();

		} catch (Exception e) {
			System.out.println("User Already logged in");
		}

		String a = loginpage.LoginHomepageTitle();
		System.out.println("Output :" + a);

		if (a.contains("Login")) {

			System.out.println("User logged in Sucessfully");

		} else {

			System.out.println("Result in page :" + a);

		}

	}

	@Test(priority = 6)

	public void logOut() throws Exception {
		Pnbloginpage logOut = PageFactory.initElements(driver, Pnbloginpage.class);

		logOut.clickLogout().click();

	}

}
