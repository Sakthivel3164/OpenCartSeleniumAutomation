package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties properties;

	@BeforeClass(groups = {"Regression","Sanity","Master","Datadriven"})
	@Parameters({ "os", "browser" })
	public void setup(@Optional String os, @Optional("chrome") String browser) throws IOException {

		FileReader fileReader = new FileReader("./src/test/resources/config.properties");
		properties = new Properties();
		properties.load(fileReader);
		logger = LogManager.getLogger(this.getClass());

		switch (browser.toLowerCase()) {

		case "chrome": {
			driver = new ChromeDriver();
			break;
		}
		case "edge": {
			driver = new EdgeDriver();
			break;
		}
		case "firefox": {
			driver = new FirefoxDriver();
			break;
		}
		default: {
			System.out.println("Invalid Browser name");
			return;
		}
		}

		driver.manage().deleteAllCookies();
		driver.get(properties.getProperty("appURL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass(groups = {"Regression","Sanity","Master","Datadriven"})
	public void tearDown() {
		driver.quit();
	}

	public String randomString() {
		String random = RandomStringUtils.secure().randomAlphabetic(5);
		return random;
	}

	public String randomNumber() {
		String random = RandomStringUtils.secure().randomNumeric(5);
		return random;
	}

	public String randomAlphaNumeric() {
		String random = RandomStringUtils.secure().randomAlphanumeric(5);
		return random;
	}
	
	public String captureScreenShot(String tname) throws IOException{
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
		
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+tname+"-"+timestamp+".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}

}
