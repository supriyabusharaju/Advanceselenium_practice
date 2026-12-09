package com.practice.ListenerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.practice.WebDriverUtility.java.UtilityClassObject;

public class Listener_Implementation implements ITestListener,ISuiteListener{
	ExtentReports report;
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
	System.out.println("suite execution started ");
	String date = new Date().toString().replaceAll(" ","_").replaceAll(":","-");
	ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/reports"+" "+date+".html");
	spark.config().setDocumentTitle("Extent Report");
	spark.config().setReportName("'Report");
	spark.config().setTheme(Theme.DARK);
	
	 report = new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS", "Windows 11");
	}

	@Override
	public void onFinish(ISuite suite) {
System.out.println("suite execution finished ");
	report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {

System.out.println(result.getMethod().getMethodName()+"--execution started---");
	test=report.createTest(result.getMethod().getMethodName());
	UtilityClassObject.setTest(test);
	UtilityClassObject.getTest().log(Status.INFO, "----EXECUTION STARTED---");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
	System.out.println(result.getMethod().getMethodName()+"--execution successful");	
	UtilityClassObject.getTest().log(Status.PASS, "----EXECUTION SUCESSFUL---");
	}

	@Override
	public void onTestFailure(ITestResult result) {
       System.out.println(result.getMethod().getMethodName()+"---execution failed ");
   	UtilityClassObject.getTest().log(Status.FAIL, "----EXECUTION FAILED---");
	TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
	String src=ts.getScreenshotAs(OutputType.BASE64);
	UtilityClassObject.getTest().addScreenCaptureFromBase64String(src,result.getMethod().getMethodName());
	
	}
@Override
public void onTestSkipped(ITestResult result) {
 System.out.println(result.getMethod().getMethodName()+"==execution skipped ");
 UtilityClassObject.getTest().log(Status.SKIP, "---EXECUTION SKIPPED---");	
}	

}
