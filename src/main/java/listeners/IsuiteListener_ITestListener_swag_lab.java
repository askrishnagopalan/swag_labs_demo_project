package listeners;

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

public class IsuiteListener_ITestListener_swag_lab implements ISuiteListener,ITestListener {
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
	Reporter.log("Report configuration",true);
	Date d=new Date();
	String newDate=d.toString().replace(" ", "_").replace(":","_");
	spark=new ExtentSparkReporter("./Reports/report_"+newDate+".html");
	spark.config().setDocumentTitle("swag_lab_result");
	spark.config().setReportName("End_to_End_Testing");
	spark.config().setTheme(Theme.DARK);
	report=new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS","Windows 11");
	report.setSystemInfo("Browser","Edge");
	
}
@Override
public void onFinish(ISuite suite) {
	report.flush();
	Reporter.log("Report backup",true);
}
@Override
public void onTestStart(ITestResult result) {
	test=report.createTest(result.getMethod().getMethodName());
	test.log(Status.INFO,"===="+result.getMethod().getMethodName()+"Execution_STARTED===");
	
}

@Override
public void onTestSuccess(ITestResult result) {
	//test=report.createTest(result.getMethod().getMethodName());
	test.log(Status.PASS,"===="+result.getMethod().getMethodName()+"Execution_SUCESSFULLY===");
	
}

@Override
public void onTestFailure(ITestResult result) {
	Reporter.log("Test Executed Failed",true);
	String testName=result.getMethod().getMethodName();
	Date d=new Date();
	String newDate=d.toString().replace(" ","_").replace(":","_");
	TakesScreenshot ts = (TakesScreenshot)base_class.Baseclass.driver;
	String scr=ts.getScreenshotAs(OutputType.BASE64);
	test.addScreenCaptureFromBase64String(scr,testName+newDate);
	test.log(Status.FAIL,"===="+testName+"FAILURE====");
}

@Override
public void onTestSkipped(ITestResult result) {
	test.log(Status.SKIP,"===="+result.getMethod().getMethodName()+"SKIPPED====");
}
}
