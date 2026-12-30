package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	WebDriver driver;

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(name = "firstname")
	WebElement txtFirstName;

	@FindBy(name = "lastname")
	WebElement txtLastName;

	@FindBy(name = "email")
	WebElement txtEmail;

	@FindBy(name = "telephone")
	WebElement txtTelephone;

	@FindBy(name = "password")
	WebElement txtPassword;

	@FindBy(name = "confirm")
	WebElement txtconfirmPassword;

	@FindBy(xpath = "//input[@name='newsletter' and @value=1]")
	WebElement radioBtnYes;

	@FindBy(name = "agree")
	WebElement chkdPolicy;

	@FindBy(css = ".btn[value='Continue']")
	WebElement btnContinue;

	@FindBy(xpath = "//div[@id='content']/h1")
	WebElement accountCreatedMsg;

	@FindBy(xpath = "//h1[text()=\"Your Account Has Been Created!\"]")
	WebElement successMsg;

	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);

	}

	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);

	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);

	}

	public void setTelephone(String phno) {
		txtTelephone.sendKeys(phno);

	}

	public void setPassword(String pass) {
		txtPassword.sendKeys(pass);

	}

	public void setConfirmPassword(String confirmPass) {
		txtconfirmPassword.sendKeys(confirmPass);

	}

	public void clickRadioButton() {
		radioBtnYes.click();
	}

	public void clickPrivacyPolicy() {
		chkdPolicy.click();
	}

	public void clickContinue() {
		btnContinue.click();

	}

	public String getConfirmationMsg() {
		try {
			return successMsg.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
	}
}
