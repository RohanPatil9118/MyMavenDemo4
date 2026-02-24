package bstackdemo.testcases;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import bstackdemo.utilities.ReadConfig;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	ReadConfig readConfig = new ReadConfig();
	String url = readConfig.getBaseUrl();
	String browser = readConfig.getBrowser();

	public static WebDriver driver;
    public static Logger logger;
	
    @BeforeClass
    public void setup() throws InterruptedException {
		switch (browser.toLowerCase()) {
		
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
			
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
			
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;	
			
		default:
		    driver =null;
		    break;

		}
		
		//implicit wait of 10 secs
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// for logging
		 logger = LogManager.getLogger("bstackdemo"); 
		 
		// open url
		driver.get(url);
		driver.manage().window().maximize();
		logger.info("url opened");
		//Thread.sleep(5000);
	}
    
    @AfterClass
    public void tearDown()
    {
   
    	 driver.close();
    	 driver.quit();
    }
}
