package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@id='content']/h2[1]")
	WebElement h2MyAccount;

	@FindBy(partialLinkText = "Logout")
	WebElement btnLogout;

	public boolean isMyAccountPageExists() {

		try {
			return h2MyAccount.isDisplayed();
		} catch (Exception e) {
			return false;
		}

	}

	public void clicklogout() {
		btnLogout.click();
	}

}
