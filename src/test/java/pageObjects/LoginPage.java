package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "#input-email[class='form-control']")
	WebElement txtBoxemail;

	@FindBy(css = "#input-password[class='form-control']")
	WebElement txtBoxPassword;

	@FindBy(css = ".btn[value]")
	WebElement btnLogin;

	public void setEmail(String email) {
		txtBoxemail.sendKeys(email);
	}

	public void setPassword(String password) {
		txtBoxPassword.sendKeys(password);
	}

	public void clickLoginButton() {
		btnLogin.click();
	}

}
