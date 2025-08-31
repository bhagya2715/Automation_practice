package utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Test;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter extendspark;
	public ExtentReports extendreport;
	public ExtentTest extenttest;
	
	String repname;
	
	public void onStart(ITestContext testcontext)
	{
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repname = "Test-Report" + timestamp + ".html";
		String reportpath = System.getProperty("user.dir")+"/reports/"+repname;
		extendspark = new ExtentSparkReporter(reportpath);
		extendspark.config().setDocumentTitle("opencart Automation Report");
		extendspark.config().setReportName("Functional Testing");
		extendspark.config().setTheme(Theme.DARK);
		
		extendreport= new ExtentReports();
		extendreport.attachReporter(extendspark);
		extendreport.setSystemInfo("Application", "Opencart");
		extendreport.setSystemInfo("Module", "Account");
		extendreport.setSystemInfo("Submodule", "Account creation");
		extendreport.setSystemInfo("Environment", "QA");
		extendreport.setSystemInfo("User Name", System.getProperty("user.name"));
		
		String os = testcontext.getCurrentXmlTest().getParameter("os");
		extendreport.setSystemInfo("Operating System", os);
		
		String browser = testcontext.getCurrentXmlTest().getParameter("browser");
		extendreport.setSystemInfo("Browser", browser);
		
	    List<String> includedgroups = testcontext.getCurrentXmlTest().getIncludedGroups();
		if(!includedgroups.isEmpty())
		{
			extendreport.setSystemInfo("Groups" ,includedgroups.toString());
		}	
		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		extenttest = extendreport.createTest(result.getTestClass().getName());
		extenttest.assignCategory(result.getMethod().getGroups());
		extenttest.log(Status.PASS,result.getName()+" got successfully executed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		extenttest = extendreport.createTest(result.getTestClass().getName());
		extenttest.assignCategory(result.getMethod().getGroups());
		
		extenttest.log(Status.FAIL,result.getName()+" got failed");
		extenttest.log(Status.FAIL,result.getThrowable().getMessage());
		
		try
		{
			String imgpath = new BaseClass().captureScreen(result.getName());
			extenttest.addScreenCaptureFromPath(imgpath);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result)
	{
		extenttest = extendreport.createTest(result.getTestClass().getName());
		extenttest.assignCategory(result.getMethod().getGroups());
		extenttest.log(Status.SKIP,result.getName()+" got skipped");
		extenttest.log(Status.INFO,result.getThrowable().getMessage());
	}
	
	public void onFinish(ITestContext testcontext)
	{
		extendreport.flush();
	}

}
