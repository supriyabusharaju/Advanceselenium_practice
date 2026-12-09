package pom_pages_vtiger_application;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class create_contact_page {
	   WebDriver driver;
	    WebDriverWait wait;
	//INITILIZATION
	public create_contact_page(WebDriver driver) {
		 this.driver = driver;
		PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	

	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement createcontact_button;
	//DECALARTION OF LASTNAME WEBELEMENT 
     @FindBy(name="lastname")
     private WebElement lastnamefield;
     
    //DECLARATION OF SUPPORT STARTDATE WEBELEMENT 
	@FindBy(name="support_start_date")
	private WebElement startdatefield;
	
	//DECLARATION OF SUPPORT ENDDATE WEBELEMENT
	@FindBy(name="support_end_date")
	private WebElement enddatefield;
	
	//DECLARATION OF ORGANAISATION NAME WEBELEMENT 
	@FindBy(name="account_name")
	private WebElement organisationname;
	
	//DECLARTION OF ADD ORGANISATION WEBELEMENT  IN THE CREATE CONTACT PAGE 
	@FindBy(xpath="//img[@src='themes/softed/images/select.gif']")
     private WebElement plus_button;
	
	//SEARCH ORGANISATION 
	//DECALARATION OF SEARCHTEXT WEBELEMENT 
	@FindBy(name="search_text")
	private WebElement searchtext;
	//DECLARATION OF THE SEACRH BUTTON WEBELEMENT 
	@FindBy(name="search")
	private WebElement search_button;
	//DECLARATION OF SAVE BUTTON 
	@FindBy(xpath="//input[@title='Save [Alt+S]' and @class='crmButton small save']")
	private WebElement save_button;
    //UTILIZATION
	//GETTERS METHOD FOR CREATE CONTACT 
	 public WebElement getcreatecontact_name() {
			return createcontact_button;
		    }
	//GETTERS METHOD FOR LASTNAME WEBELEMENT 
   private WebElement getlastnamefield() {
	return lastnamefield;
    }
   //GETTERS METHOD FOR STARTDATE WEBELEMENT 
    public WebElement get_startdatefield() {
	return  startdatefield;
    }
    //GETTERS METHOD FOR STARTDATE WEBELEMENT  
    public WebElement get_enddatefield() {
	return enddatefield;
    }
    //GETTERS METHOD FOR ORGANISATION NAME WEBELEMENT 
    public WebElement get_organisationname() {
    	return organisationname;
    }
    //GETTERS METHOD FOR ADD ORGANISATION WEBELEMENT 
    public WebElement get_plusbutton() {
    	return plus_button;
    }
    //GETTERS METHOD FOR SEARCH TEXT WEBELEMENT 
    private WebElement get_searchtext() {
    	return searchtext;
    }
    //GETTERS METHOD FOR SEARCH BUTTON WEBELEMENT 
    private WebElement get_searchbutton() {
    	return search_button;
    }
    //GETTERS METHOD FOR SAVE BUTTON
    private WebElement get_savebutton() {
    	return save_button;
    }
    //METHOD TO CREATE CONTACT USING LAST NAME 
    public void create_contact_using_last_name(String l_name) {
    	wait.until(ExpectedConditions.elementToBeClickable(getcreatecontact_name()));
        getcreatecontact_name().click();
        wait.until(ExpectedConditions.visibilityOf(getlastnamefield()));
        getlastnamefield().sendKeys(l_name);
        // Wait for save button and click
        wait.until(ExpectedConditions.elementToBeClickable(get_savebutton()));
        get_savebutton().click();
    }
    //METHOD TO CREATE CONTACT USING LAST NAME START DATE END DATE 
    public void create_contact_using_last_name_n_start_end_date(String l_name,String s_date,String e_date) {
    	getcreatecontact_name().click();

    	getlastnamefield().sendKeys(l_name);
    
    	get_startdatefield().sendKeys(s_date);

    	get_enddatefield().sendKeys(e_date);
   
    	//need to write script for save button 
    }
}
