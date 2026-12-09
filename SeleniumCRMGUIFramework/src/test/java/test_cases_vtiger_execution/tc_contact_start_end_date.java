package test_cases_vtiger_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.practice.FileUtility.java.FileUtility;

import base_class_vtiger_application.base_class_vtiger_application;
import pom_pages_vtiger_application.create_contact_page;
import pom_pages_vtiger_application.create_home_page;
import pom_pages_vtiger_application.create_login_page;

public class tc_contact_start_end_date extends base_class_vtiger_application {
	@Test(groups="rt")
	
	public void test() {

		 //to click  on contacts link in home page 
		 create_home_page hp = new create_home_page(driver);
		 String expected_url ="http://49.249.29.4:8888/";
			Assert.assertEquals(actual_url, expected_url);
			System.out.println("URL IS MATCHING ");
			String expected_title="vtiger CRM 5 - Commercial Open Source CRM";
	       Assert.assertEquals(actual_title, expected_title);
	       System.out.println("TITLE IS MATCHING");
		 hp.getContacts_link().click();
		 System.out.println("clicked contacts link suceesfully ");
		 
		 //to create contact using last name start date and end date 
		 create_contact_page cp = new create_contact_page(driver);
		 cp.create_contact_using_last_name_n_start_end_date(last_name,start_date , end_date);
	}
}
