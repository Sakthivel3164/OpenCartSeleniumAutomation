package utilities;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extentReporter;
	public ExtentTest test;

	String reportName;

	@Override
	public void onStart(ITestContext context) {

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
		reportName = "Test-Report - " + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + reportName);

		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Ficntoional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.getExecuted().compareAndExchange(false, false);

		extentReporter = new ExtentReports();
//		To attach the extentsparkreporter and the extentReports
		extentReporter.attachReporter(sparkReporter);

		extentReporter.setSystemInfo("Computer Name", "localhost");
		extentReporter.setSystemInfo("Environment", "QA");
		extentReporter.setSystemInfo("Tester Name", "Sakthi");
//		extentReporter.setSystemInfo("OS", "Windows");
		extentReporter.setSystemInfo("Browser", "Chrome");
		extentReporter.setSystemInfo("Test Type", "Regression");

		extentReporter.setSystemInfo("User Name", System.getProperty("user.name"));

		String os = context.getCurrentXmlTest().getParameter("os");
		extentReporter.setSystemInfo("OS", os);

		String browser = context.getCurrentXmlTest().getParameter("browser");
		extentReporter.setSystemInfo("browser", browser);

		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty()) {
			extentReporter.setSystemInfo("Groups", includedGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result) {
		test = extentReporter.createTest(result.getTestClass().getName());
//		test = extentReporter.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, "Test case is passsed:" + result.getName());
	}

	public void onTestFailure(ITestResult result) {
		test = extentReporter.createTest(result.getTestClass().getName());
		test.log(Status.FAIL, "Test case is failed:" + result.getName());

		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.INFO, "Test case failure cause is:" + result.getThrowable().getMessage());

		try {
			String screenshotPath = new BaseClass().captureScreenShot(result.getName());
			test.addScreenCaptureFromPath(screenshotPath);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void onTestSkipped(ITestResult result) {
		test = extentReporter.createTest(result.getTestName());
		test.assignCategory(result.getMethod().getGroups());

		test.log(Status.SKIP, "Test case skipped:" + result.getName());
		test.log(Status.INFO, result.getThrowable().getMessage());
	}

	public void onFinish(ITestContext context) {
		extentReporter.flush();

		String pathOfExtentReport = System.getProperty("user.dir") + "/reports/" + reportName;

		File extentReport = new File(pathOfExtentReport);

		try {
			if (extentReport.exists()) {

				new ProcessBuilder("cmd", "/c", "start", "", extentReport.toURI().toString()).start();

				System.out.println("Extent Report opened successfully");

			} else {
				System.out.println("Extent Report not found: " + pathOfExtentReport);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
