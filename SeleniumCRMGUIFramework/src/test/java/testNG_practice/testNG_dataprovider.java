package testNG_practice;

import org.openqa.selenium.WebDriver;import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.practice.FileUtility.java.FileUtility;

import pom_pages_vtiger_application.create_login_page;

//create excel sheet which have data that need to be entered in the vtiger application 
public class testNG_dataprovider {
	
@DataProvider
public Object[][] data() throws Throwable {
	//create instance for excel utility since it has methods to get the data from the excel sheet 
	FileUtility flib = new FileUtility();
	int rowcount=flib.get_last_row_count("‪C:\\Users\\Lenovo\\Desktop\\data\\vtiger_data.xlsx","Sheet1");
	Object[][] objarr = new Object[rowcount][6];
	for(int i=0;i<rowcount;i++) {
		//driver data
		objarr[i][0]=flib.get_data_from_excel_file("C:\\Users\\Lenovo\\Desktop\\data\\vtiger_data.xlsx", "Sheet1", i,0);
		//username  data 
		objarr[i][0]=flib.get_data_from_excel_file("C:\\Users\\Lenovo\\Desktop\\data\\vtiger_data.xlsx", "Sheet1", i,1);
		//password data 
		objarr[i][1]=flib.get_data_from_excel_file("C:\\Users\\Lenovo\\Desktop\\data\\vtiger_data.xlsx", "Sheet1", i,2);
	}
	return objarr;
}

@Test(dataProvider ="data")
public void use_data_for_vtiger(WebDriver driver,String username,String password) {
	
	 // Launch browser
    driver = new ChromeDriver();

    // Maximize browser
    driver.manage().window().maximize();

    // Navigate to V tiger application
    driver.get("http://49.249.29.4:8888/");

	//taking help of pom pages to login to the v tiger application 
	//receving data from the excel sheets and using them in the test scripts 
	create_login_page lp = new create_login_page(driver);
	lp.logintoapp(driver, username, password);
	

}
}
