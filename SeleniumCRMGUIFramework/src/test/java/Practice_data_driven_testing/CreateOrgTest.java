package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CreateOrgTest {

	public static void main(String[] args) throws Throwable {
		//STEP-1 LOGIN 
		//STEP-2 NAVIGATE TO ORGANISATION MODULE 
		//STEP-3 CLICK ON "CREATE ORGANISATION BUTTON 
		//STEP-4 ENTER ALL THE DETAILS & CREATE NEW ORGANISATION 
		//STEP 5 VERIFY ORGANISATION NAME IN HEADER OF THE MSG 
		//STEP-6 LOGOUT
		//READ COMMON DATA FROM PROPERTY FILE 
		FileInputStream fis= new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties");
		Properties pobj= new Properties();
		pobj.load(fis);
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		//READ TEST SCRIPT DATA FROM EXCEL FILE 
		FileInputStream fi = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\testscriptdata.xlsx");
		 Workbook wb=	WorkbookFactory.create(fi);
		 Sheet sh = wb.getSheet("org");
	   Row row =sh.getRow(1);
	    Cell cel = row.getCell(3);
	    String data = cel.getStringCellValue();
	   System.out.println(data);
	   
	   
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
			}else if(BROWSER.equals("firefox")) {
				driver = new FirefoxDriver();
			}else if(BROWSER.equals("edge")) {
				driver = new EdgeDriver();
			}else {
				driver = new FirefoxDriver();
			}
		//LOGIN
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		//NAVIGATE TO ORGANIZATION MODULE
		driver.findElement(By.linkText("Organizations")).click();
		//CLICK ON CREATE ORGANISATION 
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		//ENTER ALL THE DETAILS AND CREATE NEW ORGANISATION 
		driver.findElement(By.name("accountname")).sendKeys(data);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//LOGOUT
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG' ]"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();
	}

}
