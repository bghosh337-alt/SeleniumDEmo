package Listener;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener,ISuiteListener{
	public ExtentSparkReporter spark; 
	public ExtentReports report;
	public ExtentTest test; 
	@Override
	public void onStart(ISuite suite) {
		{
		    // Log configuration start
		    Reporter.log("Report configuration", true);

		    // Generate a timestamp for the report file name
		    Date d = new Date();
		    String newDate = d.toString().replace(" ", "_").replace(":", "_");

		    // Initialize the Spark Reporter with a unique file path
		    // NOTE: A closing double quote was added to the file path.
		    spark = new ExtentSparkReporter("./AdvanceReports/report_" + newDate + ".html");

		    // Configure the appearance and title of the report
		    spark.config().setDocumentTitle("NinzaCRM Test Suite Results");
		    spark.config().setReportName("CRM Report");
		    spark.config().setTheme(Theme.DARK);

		    // Initialize the main Extent Reports object
		    report = new ExtentReports();

		    // Attach the configured reporter
		    report.attachReporter(spark);

		    // Add system/environment information to the report
		    report.setSystemInfo("OS", "Windows 11");
		    report.setSystemInfo("Browser", "Edge");
		}
	}
		@Override
		public void onFinish(ISuite suite) { 
		    report.flush(); 
		    Reporter.log("Report backup", true); 
		} 

		@Override 
		public void onTestStart(ITestResult result) { 
		    test = report.createTest(result.getMethod().getMethodName()); 
		    test.log(Status.INFO, "====" + result.getMethod().getMethodName() + " Execution STARTED===="); 
		}
		@Override
		public void onTestSuccess(ITestResult result) {

		test.log(Status.PASS,"====="+result.getMethod().getMethodName()+"SUCCESS=====");

		}

		@Override
		public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName(); Date d=new Date();
		String newDate = d.toString().replace(" ","_").replace(":","_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver; String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testName+newDate);

		test.log(Status.FAIL,"====="+testName+" FAILURE=====");

		}

		@Override
		public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP,"====="+result.getMethod().getMethodName()+" SKIPPED=====");
		}

	}
