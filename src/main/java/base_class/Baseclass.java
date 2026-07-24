package base_class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import business_Utilities.Swag_labs_Quit;
import business_Utilities.Swag_labs_element_RELOGIN;
import business_Utilities.Swag_labs_elements_LOGIN_page;
import generic_Utilities.Swag_Utility_Property;

public class Baseclass {
public static WebDriver driver;
public Swag_Utility_Property pro= new Swag_Utility_Property();
@BeforeSuite
public void Before_suite() {
	Reporter.log("Connected to Database",true);
}
@BeforeTest
public void Before_Test() {
	Reporter.log("Pre-Condition Satisfied",true);
}
//@Parameters(Browser)
@BeforeClass
public void Before_class() throws Throwable {
	String BROWSER=pro.swag_property("Browser");
	
	if(BROWSER.equalsIgnoreCase("Chrome")) {
		driver=new ChromeDriver();}
	else if(BROWSER.equalsIgnoreCase("Edge")){
		//driver=new EdgeDriver();
		EdgeOptions options = new EdgeOptions();

	    options.addArguments("--headless=new");
	    options.addArguments("--disable-gpu");
	    options.addArguments("--no-sandbox");
	    options.addArguments("--disable-dev-shm-usage");
	    options.addArguments("--remote-allow-origins=*");

	    driver = new EdgeDriver(options);
	}
	else driver= new FirefoxDriver();

	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
}


@BeforeMethod
public void BeforeMethod() throws Throwable {
	String URL=pro.swag_property("Url");
	String US=pro.swag_property("Username");
	String PW=pro.swag_property("Password");
	driver.get(URL);
	Swag_labs_elements_LOGIN_page sw= new Swag_labs_elements_LOGIN_page(driver);
	sw.Swag_labs_login(US,PW);
}

@org.testng.annotations.AfterMethod
public void AfterMethod() {
	Swag_labs_element_RELOGIN re=new Swag_labs_element_RELOGIN(driver);
	re.Swag_labs_relogin();
}
@AfterClass
public void AfterClass() {
	Swag_labs_Quit qq= new Swag_labs_Quit(driver);
	qq.QQuit();
}
@AfterTest
public void After_Test() {
	Reporter.log("Post-Condition Satisfied",true);
}
@AfterSuite
public void After_suite() {
	Reporter.log("Disconnected to Database",true);
}
}
