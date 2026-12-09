package pom_pages_vtiger_application;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.practice.WebDriverUtility.java.WebDriverUtility;

public class create_login_page {
	public create_login_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="user_name")
	private WebElement usernametxt;

	@FindBy(name="user_password")
	private WebElement passwordtxt;
	
	@FindBy(id="submitButton")
	private WebElement login_button;
	
public WebElement getUsername() {
		return usernametxt;
	}
	public WebElement getPassword() {
		return passwordtxt;
	}
public WebElement getLogin_button() {
		return login_button;
	}
//METHOD TO LOGIN TO VTIGER APPLICATION 
	public void logintoapp(WebDriver driver,String username,String password) {
		WebDriverUtility  w = new WebDriverUtility();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         usernametxt.sendKeys(username);
	   passwordtxt.sendKeys(password);
     getLogin_button().click();
	}
	
	public void logintoapp_1(String username,String password) {
		WebDriverUtility  w = new WebDriverUtility();
         usernametxt.sendKeys(username);
		passwordtxt.sendKeys(password);
       getLogin_button().click();
	}
}
