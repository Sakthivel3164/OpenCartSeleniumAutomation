package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	LoginPage loginPage;

	@Test(groups = {"Regression","Master"})
	public void verifyLogin() {
		logger.info("***********TC002_LoginTest****************");

		try {
			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			homePage.ClickLogin();
			
			
			logger.info("Login Credentials");
			loginPage = new LoginPage(driver);
			loginPage.setEmail(properties.getProperty("email"));
			loginPage.setPassword(properties.getProperty("password"));
			loginPage.clickLoginButton();

			MyAccountPage accountPage = new MyAccountPage(driver);
			boolean isMyAccountPageDisplayed = accountPage.isMyAccountPageExists();

			Assert.assertTrue(isMyAccountPageDisplayed, "Login Failed");
		} catch (Exception e) {
			// : handle exception
			Assert.fail();
		}

	}
}
