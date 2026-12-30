package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	HomePage homePage;
	AccountRegistrationPage page;

	@Test(groups = {"Sanity","Master"})
	public void verify_account_Registration() {

		logger.info("********* Starting TC001_AccountRegistrationTest **********");

		try {
			homePage = new HomePage(driver);
			homePage.clickMyAccount();
			logger.info("Clicked myAccount");

			homePage.clickRegister();
			logger.info("Clicked Register");
			page = new AccountRegistrationPage(driver);

			logger.info("Providing Customer Deetails");
			page.setFirstName(properties.getProperty("fname"));
			page.setLastName(properties.getProperty("lname"));
			page.setEmail(randomString() + "@gmail.com");
			page.setTelephone(properties.getProperty("telephone"));
			page.setPassword(properties.getProperty("password"));
			page.setConfirmPassword(properties.getProperty("password"));
			page.clickRadioButton();
			page.clickPrivacyPolicy();
			page.clickContinue();

			logger.info("Validating Expected Message");
			if (page.getConfirmationMsg().equals("1Your Account Has Been Created!")) {
				Assert.assertTrue(true, null);
			} else {
				logger.error("Test Failed");
			}

		} catch (Exception e) {
			logger.error("Test Failed");
			logger.debug("debug logs");
			Assert.fail();
		}

	}

}
