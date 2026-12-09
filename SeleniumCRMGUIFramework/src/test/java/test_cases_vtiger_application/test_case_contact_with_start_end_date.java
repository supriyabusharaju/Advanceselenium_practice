package test_cases_vtiger_application;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.practice.FileUtility.java.FileUtility;

import pom_pages_vtiger_application.create_contact_page;
import pom_pages_vtiger_application.create_home_page;
import pom_pages_vtiger_application.create_login_page;

public class test_case_contact_with_start_end_date {
@Test
public void create_contact_using_satrt_and_end_date() throws Throwable {
	FileUtility flib = new FileUtility();
	String url=flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "url");
	String user_name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties","username");
	String pass_word = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "password");
	String last_name = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "lastname");
	String start_date =flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "startdate");
	String end_date = flib.get_Data_from_property_file("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties", "enddate");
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
		    // Navigate to the application before logging in
			  driver.manage().window().maximize();
			  System.out.println(url);
			    driver.get(url);
			    
			    // TO LOGIN TO THE APPLICATION
				create_login_page lp = new create_login_page(driver);
				lp.logintoapp(driver, user_name, pass_word);
				 System.out.println("Login successful");
				 
				 //to click  on contacts link in home page 
				 create_home_page hp = new create_home_page(driver);
				 hp.getContacts_link().click();
				 System.out.println("clicked contacts link suceesfully ");
				 
				 //to create contact using last name start date and end date 
				 create_contact_page cp = new create_contact_page(driver);
				 cp.create_contact_using_last_name_n_start_end_date(last_name,start_date , end_date);
				 driver.quit();
}
}
