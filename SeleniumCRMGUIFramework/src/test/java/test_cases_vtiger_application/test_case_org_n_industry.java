package test_cases_vtiger_application;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.practice.FileUtility.java.FileUtility;

import pom_pages_vtiger_application.create_home_page;
import pom_pages_vtiger_application.create_login_page;
import pom_pages_vtiger_application.create_organisation_page;

public class test_case_org_n_industry {
@Test
public void create_org_n_industry_name() throws Throwable {
	FileUtility flib = new FileUtility();
	String url = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "url");
	String user_name=flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "username");
	String pass_word = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties","password");
	String org_name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "organisationname");
	String phone_number = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "phonenumber");
	String industry__name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "industryname");
	 WebDriver driver = null;
	String browser ="chrome";
	
	 //to create object for driver   
	if(browser.equals("chrome")) {
		driver=new ChromeDriver();
	}
	else if(browser.equals("firefox")) {
		driver=new FirefoxDriver();
	}
	else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	System.out.println("intialized driver");
	
	 // Navigate to the application before logging in
	  driver.manage().window().maximize();
	  System.out.println(url);
	    driver.get(url);
	    
	    // TO LOGIN TO THE APPLICATION
		create_login_page lp = new create_login_page(driver);
		lp.logintoapp(driver, user_name, pass_word);
		 System.out.println("Login successful");
		 
		//TO CLICK ON THE ORGANISATION LINK
			create_home_page hp = new create_home_page(driver);
			hp.click_org_link();
			System.out.println("org link");
		
		
			//TO NAVIGATE TO THE ORGANISATIONS PAGE 
			create_organisation_page op = new create_organisation_page(driver);
			op.create_org_using_org_industry_name(org_name, industry__name);
			driver.quit();
}
}
