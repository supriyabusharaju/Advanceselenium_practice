package test_cases_vtiger_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.practice.FileUtility.java.FileUtility;

import base_class_vtiger_application.base_class_vtiger_application;
import pom_pages_vtiger_application.create_home_page;
import pom_pages_vtiger_application.create_login_page;
import pom_pages_vtiger_application.create_organisation_page;

public class tc_org_phone_number extends base_class_vtiger_application {
	@Test(groups = "st", retryAnalyzer =com.practice.ListenerUtility.RetryAnalyzer.class)
	public void test() {
		//TO CLICK ON THE ORGANISATION LINK
		create_home_page hp = new create_home_page(driver);
		String expected_url ="http://49.249.29.4:8888/";
		Assert.assertEquals(actual_url, expected_url);
		System.out.println("URL IS MATCHING ");
		String expected_title="vtiger CRM 5 - Commercial Open Source CRM";
       Assert.assertEquals(actual_title, expected_title);
       System.out.println("TITLE IS MATCHING");
		hp.click_org_link();
		System.out.println("org link");
		wlib.waitForPageLOad(driver, 10);
		//TO NAVIGATE TO THE ORGANISATIONS PAGE 
		create_organisation_page op = new create_organisation_page(driver);
		op.create_org_using_org_ph_num(org_name, phone_number); //collecting data from properties file and passing as arguments to this method 
		
	}
	
}
