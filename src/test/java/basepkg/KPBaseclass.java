package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.ADDproperty;
import pagepkg.Homepage;
import pagepkg.KPLoginPage;



public class KPBaseclass {
	public static WebDriver driver;
	public static KPLoginPage Login;
	public static Homepage Homepage;
	public static ADDproperty Addproperty;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	@BeforeTest
	public void setup()
	{
		reporter=new ExtentSparkReporter("./Reports/Keralapropertyreport.html");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname","localhost");
		extent.setSystemInfo("os", "windows 10");
		extent.setSystemInfo("Tester name", "Keerthi");
		extent.setSystemInfo("Browser Name", "Chrome");
		driver = new ChromeDriver();
	
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void bfrmthd()
	{
		driver.get("https://keralaproperty.in/member/login/");
		Login  = new KPLoginPage(driver);
		Homepage  = new Homepage(driver);
		Addproperty = new ADDproperty(driver);
		
		
		
	}
	@AfterTest
	public void teardown()
	{
		extent.flush();
		driver.quit();
	}
	@AfterMethod
	public void browserclose(ITestResult result)
	{
		

	        if (result.getStatus() == ITestResult.FAILURE) 
	        {
	            test.log(Status.FAIL,"test case failed is"+result.getName());
	            test.log(Status.FAIL,"test case failed is"+result.getThrowable());
	            
	        } 
	        else if (result.getStatus() == ITestResult.SKIP) 
	        {
	        	test.log(Status.SKIP,"test case Skipped is"+result.getName());
	        }
	        else if(result.getStatus()==ITestResult.SUCCESS)
	        {
	        	
	        	test.log(Status.PASS,"test case Passed is"+result.getName());
	        	
	       
	    }
	}


}
