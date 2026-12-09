package pom_pages_vtiger_application;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class create_home_page {
	//INITILIZATION
	public create_home_page(WebDriver driver ) {
		PageFactory.initElements(driver, this);
	}
	//DECLARATION
	//ORGANISATION LINK IN HOME PAGE 
	@FindBy(xpath="//a[text()='Organizations']")
	private WebElement organisations_link;
	
	//CONTACTS LINK IN HOME PAGE
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement contacts_link;
	
	
	//UTILIZATION
	public WebElement getOrganisations_link() {
		return organisations_link;
	}

	public WebElement getContacts_link() {
		return contacts_link;
	}
	//METHODS 
	//METHOD TO CLICK ORGANISATION LINK
	public void click_org_link() {
		getOrganisations_link().click();
	}
	//METHOD TO CLICK CONTACT LINK 
	public void click_contact_link() {
		getContacts_link().click();
	}
	
}
