package base_class_vtiger_application;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import com.practice.FileUtility.java.FileUtility;
import com.practice.WebDriverUtility.java.UtilityClassObject;
import com.practice.WebDriverUtility.java.WebDriverUtility;

import pom_pages_vtiger_application.create_login_page;

public class base_class_vtiger_application {
	
	 // 1. GLOBAL VARIABLES
   public  WebDriver driver = null;
   public  String url;
   public  String user_name;
   public  String pass_word;
   public  String org_name;
   public String phone_number;
   public String industry__name;
   public String last_name;
  public  String start_date;
   public String end_date;
   public String actual_title;
   public String actual_url;
  public  WebDriverUtility wlib;
  //before class annotation  
@BeforeClass
public void beforeclass() throws Throwable {
	///launching the browser 
	FileUtility flib= new FileUtility();
 wlib= new WebDriverUtility();
	 url = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "url");
	 user_name=flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "username");
	 pass_word = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties","password");
	 org_name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "organisationname");
	 phone_number = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "phonenumber");
 industry__name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "industryname");
	last_name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "lastname");
	 start_date =flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "startdate");
	 end_date = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "enddate");
	String browser ="chrome";
	if(browser.equals("chrome")) {
		driver=new ChromeDriver();
	}
	else if(browser.equals("firefox")) {
		driver=new FirefoxDriver();
	}
	else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	System.out.println("driver");
	UtilityClassObject.setDriver(driver);
 wlib.waitForPageLOad(driver, 10);
}
//before method annotation
@BeforeMethod
public void before_method() {
	 // Navigate to the application before logging in
	  //driver.manage().window().maximize();
	   // driver.get(url);
	
		UtilityClassObject.getDriver().get(url);
		actual_url = UtilityClassObject.getDriver().getCurrentUrl();
		 actual_title=UtilityClassObject.getDriver().getTitle();
	
	  // TO LOGIN TO THE APPLICATION
	create_login_page lp = new create_login_page(UtilityClassObject.getDriver());
	lp.logintoapp(UtilityClassObject.getDriver(), user_name, pass_word);
}

@AfterClass
public void after_class() {
	 if (UtilityClassObject.getDriver() != null) {
		 UtilityClassObject.getDriver().close();
     }

     System.out.println("excetion completed ");
}
@AfterSuite
public void after_suite() {
	System.out.println("COMPLETE");
}
}

