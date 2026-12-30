package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider = "loginData", dataProviderClass = DataProviders.class, groups = {"Datadriven","Master"})
	public void verifyLoginDDT(String email, String password, String expectedResult) {

		try {
			logger.info("*****Starting TC003_LoginDDT*******");

			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			homePage.ClickLogin();

//			Login
			LoginPage loginPage = new LoginPage(driver);
			loginPage.setEmail(email);
			loginPage.setPassword(password);
			loginPage.clickLoginButton();

			MyAccountPage myAccountPage = new MyAccountPage(driver);
			boolean isLoggedIn = myAccountPage.isMyAccountPageExists();

			if (expectedResult.equalsIgnoreCase("Valid")) {

				if (isLoggedIn == true) {
					myAccountPage.clicklogout();
					Assert.assertTrue(true);

				} else
					Assert.assertTrue(false);

			} else if (expectedResult.equalsIgnoreCase("Invalid")) {

				if (isLoggedIn == true) {
					myAccountPage.clicklogout();
					Assert.assertTrue(false);
				} else
					Assert.assertTrue(true);
				
			}

		} catch (Exception e) {
			Assert.fail();

		}
		logger.info("TC003_LoginDDT Finished");
	}

}
