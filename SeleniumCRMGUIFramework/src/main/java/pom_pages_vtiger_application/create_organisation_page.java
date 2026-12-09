package pom_pages_vtiger_application;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class create_organisation_page {
	   public boolean actual_button_clicked;
	//INTIALIZATION
	public create_organisation_page(WebDriver driver) {
		PageFactory.initElements(driver, this); 
	}
	

    // DECLARATION
	@FindBy(xpath = "(//span[text()='Search' and @class='moduleName'])[1]")
	public WebElement org_header;
    //DECLARATION 
	//IDENTIFYING PLUS BUTTON IN ORGANISATION PAGE 
	@FindBy(xpath="(//img[@title='Create Organization...'])")
	private WebElement plus_button;
	//IDENTIFYING SAVE BUTTON 
	@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement save_button;
	
	public WebElement getPlus_button() {
		return plus_button;
	}
	public WebElement getSave_button() {
		return save_button;
	}

	//IDENTIFYING THE ORGANISATION FIELD
	@FindBy(name="accountname")
	private WebElement organisation_name;
	
	//IDENTIFYING PHONE NUMBER FIELD	
	@FindBy(id="phone")
	private WebElement phone_number;
	
	//IDENTIFYING INDUSTRY FIELD
	@FindBy(name="industry")
	private WebElement industryfield;
	
	//UTILIZATION
//	 public WebElement getcreateOrganisation_name() {
//			return plus_button;
//		    }
	//GETTERS METHOD FOR CREATE ORGANISATION FIELD
    public WebElement getOrganisation_name() {
	return organisation_name;
    }
    //GETTERS METHOD FOR PHONE NUMBER FIELD 
  		public WebElement getPhone_number() {
  			return phone_number;
  		}
  	//GETTERS METHOD FOR INDUSTRY FIELD 
  		public WebElement getIndustryfield() {
  			return industryfield;
  		}
  //METHOD TO CREATE ORG USING ORG NAME 
  		 public void create_org_using_org_name(String o_name) {
  			getPlus_button().click();
  			getOrganisation_name().sendKeys(o_name);
  			getSave_button().click();
  			   		  }
  		 //METHOD TO CREATE ORG USING ORGANISATION NAME AND PHONE NUMBER 
  		 public void create_org_using_org_ph_num(String o_name,String ph_number) {
  			 getPlus_button().click();
  			 getOrganisation_name().sendKeys(o_name);
  		    getPhone_number().sendKeys(ph_number);
  		    getSave_button().click();
 			}
  		 //METHOD TO CREATE ORG USING ORGANISATION NAME AND INDUSTRY 
  		 public void create_org_using_org_industry_name(String o_name,String industry_name) {
  			 
  			 getPlus_button().click();
  			
  			 getOrganisation_name().sendKeys(o_name);
  		
  			 getIndustryfield().sendKeys(industry_name);
  		
  			getSave_button().click();
		
  		 }
}	 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  			 
  		 
	

