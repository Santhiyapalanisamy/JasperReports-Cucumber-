package com.report;

import java.io.File;
import java.io.IOException;


import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReportClass {
	public static ExtentSparkReporter sparkReporter;
	public static ExtentReports extent;
	public static ExtentTest test;

	
	@BeforeTest
	public static void startReport() {
		File file = new File("TestCaseReport.html");
		sparkReporter = new ExtentSparkReporter(file);
//		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//TestReports//"
//				+ fileName + ".html");
		
		sparkReporter.config().setDocumentTitle("Automation Report");// Title of the report
		sparkReporter.config().setReportName("Automated by Santhiya");// Name of the report
		sparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
     	extent.attachReporter(sparkReporter);
		extent.setSystemInfo("HostName", "LocalHost");
		extent.setSystemInfo("OS", "Windows10");
		extent.setSystemInfo("User", "santhiya.palanisamy");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Test Environment", "GL 2.4_Regression Testing_Round-2");
		

		test= extent.createTest("Tags");
		test.assignCategory("Regression Testing")
		.pass("The test 'Tags' was assigned by the tag <span class='badge badge-primary'>Regression Testing</span>");

		test= extent.createTest("Authors");
		test.assignAuthor("AssignedBY:  Karthikeyan")
		.pass("This test 'Karthikeyan' was assigned by a special kind of author tag.");

		test= extent.createTest("Devices");
		test.assignDevice("Chrome")
		.pass("This test 'Chrome' was assigned by a special kind of devices tag.");

		

	}

	@BeforeMethod
	public static void login() {		
		// WebDriverManager.chromedriver().setup();
//	WebDriver driver = new ChromeDriver();
//	driver.get("https://lms-stg-globallearn2.trialinteractive.com/");
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}
	
@Test
private void test() {
	test= extent.createTest("Tags");
	test.assignCategory("Regression Testing")
	.pass("The test 'Tags' was assigned by the tag <span class='badge badge-primary'>Regression Testing</span>");

}
	@AfterMethod
	public static void tearDown(ITestResult result) throws IOException {

		if (result.getStatus() == ITestResult.FAILURE) {

		test.log(Status.FAIL, "TEST CASE FAILED IS" + result.getThrowable());// to add error/ exception

			// String screenshotPath = ReportClass.getScreenshot(driver, result.getName());
			// test.log(Status.FAIL, (Markup)
			// test.addScreenCaptureFromPath(screenshotPath));

		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "TEST CASE SKIPPED IS " + result.getName());

		}

		else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "TEST CASE PASSED IS " + result.getName());

		}
	}


	

	
	@AfterTest
	public static void endReport() throws IOException {
//		test.info("test completed");
//		extent.flush();
//		driver.quit();
//		Desktop.getDesktop().browse(new File("testReport.html").toURI());
	}
}
