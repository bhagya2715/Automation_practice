package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties prop;
	@Parameters({"os","browser"})
	@BeforeClass(groups= {"sanity","regression","master"})
	public void setup(String os,String br) throws IOException
	{
		FileInputStream fs = new FileInputStream("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(fs);
		logger = LogManager.getLogger(this.getClass());
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
			}
			if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching OS found");
			}
			
			switch(br.toLowerCase())
			{
			case "chrome" : capabilities.setBrowserName("chrome");break;
			case "edge" : capabilities.setBrowserName("edge");break;
			default : System.out.println("no matching browser");return;
			}
			
			driver = new RemoteWebDriver(new URL(""),capabilities);
		}
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		switch(br.toLowerCase())
		{
		case "chrome"  : driver = new ChromeDriver(); break;
		case "edge"    : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("invalid browser"); return;
		}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
	}
	@AfterClass(groups= {"sanity","regression","master"})
	public void teardown()
	{
		driver.quit();
	}
	
	public String randomalphabetic()
	{
		String randomalphabetic = RandomStringUtils.randomAlphabetic(6);
		return randomalphabetic;
		
	}
	
	public String randomnumeric()
	{
		String randomanumeric = RandomStringUtils.randomNumeric(5);
		return randomanumeric;
		
	}
	
	public String randomalphanumeric()
	{
		String randomalphabetic = RandomStringUtils.randomAlphabetic(6);
		String randomanumeric = RandomStringUtils.randomNumeric(5);
		return(randomalphabetic+randomanumeric);
		
	}
	
	public String captureScreen(String ssname)
	{
		String timestamp = new SimpleDateFormat("yyyymmddhhmmss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		String targetfilepath = System.getProperty("user.dir")+"\\screenshots\\" + ssname + "_" + timestamp + ".png";
		File targetfile = new File(targetfilepath);
		sourcefile.renameTo(targetfile);
		
		return targetfilepath;
		
	}

}
