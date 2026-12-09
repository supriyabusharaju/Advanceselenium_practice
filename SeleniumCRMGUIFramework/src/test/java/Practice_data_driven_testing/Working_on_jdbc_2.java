package Practice_data_driven_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_on_jdbc_2 {
public static void main(String[] args) {
	//CREAE PPPROJECT  IN GUI  USING SELENIUM CODE
	String projectname ="instagaram_1";
	WebDriver driver = new FirefoxDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://localhost:8084");
	driver.findElement(By.id("username")).sendKeys("rmgyantra");
	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	driver.findElement(By.xpath("//buttpn[text()='Sign in']")).click();
	
	driver.findElement(By.linkText("Projects")).click();
	driver.findElement(By.xpath("//span[text()='Create Project']")).click();
	driver.findElement(By.name("projectName")).sendKeys(projectname);
	driver.findElement(By.name("createdBy")).sendKeys("deepak");
	
	Select sel = new Select(driver.findElement(By.name("status")));
	sel.selectByVisibleText("On Going");
	driver.findElement(By.xpath("//input[@value='Add Project']")).click();
	
//VERIFY THE PROJECT IN BACKEND USING JDBC 
	
}
}
