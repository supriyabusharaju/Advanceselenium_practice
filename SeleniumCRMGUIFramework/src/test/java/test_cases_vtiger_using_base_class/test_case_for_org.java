package test_cases_vtiger_using_base_class;

import org.testng.annotations.Test;

import base_class_vtiger_application.base_class_vtiger_application;
import pom_pages_vtiger_application.create_home_page;
import pom_pages_vtiger_application.create_organisation_page;

public class test_case_for_org extends base_class_vtiger_application {
@Test 
public void test_case() {
	 //actions to be performed on the web elements 
		//TO CLICK ON THE ORGANISATION LINK
		create_home_page hp = new create_home_page(driver);
		hp.click_org_link();
		System.out.println("org link");
		
		//TO NAVIGATE TO THE ORGANISATION PAGE 
		create_organisation_page op = new create_organisation_page(driver);
		op.create_org_using_org_name(org_name);
		
}
}
