package test_cases_vtiger_using_base_class;

import org.testng.annotations.Test;

import base_class_vtiger_application.base_class_vtiger_application;
import pom_pages_vtiger_application.create_contact_page;
import pom_pages_vtiger_application.create_home_page;

public class test_case_for_contact_with_start_end_date extends base_class_vtiger_application {
@Test
public void test() {

	 //to click  on contacts link in home page 
	 create_home_page hp = new create_home_page(driver);
	 hp.getContacts_link().click();
	 System.out.println("clicked contacts link suceesfully ");
	 
	 //to create contact using last name start date and end date 
	 create_contact_page cp = new create_contact_page(driver);
	 cp.create_contact_using_last_name_n_start_end_date(last_name,start_date , end_date);
}
}
