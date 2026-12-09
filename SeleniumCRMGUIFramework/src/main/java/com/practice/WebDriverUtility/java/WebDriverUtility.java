package com.practice.WebDriverUtility.java;

import java.lang.module.ModuleDescriptor.Builder;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	//wait for page to load
		public void waitForPageLOad(WebDriver driver ,int time) {
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(time));
		}

	//METHODS FOR WAITS 
public void apply_implicit_wait(WebDriver driver,int time_in_milli_seconds) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time_in_milli_seconds));
	}
public void explicit_wait_element_to_be_visible(WebDriver driver, WebElement element,int time_in_milli_seconds) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time_in_milli_seconds));
	wait.until(ExpectedConditions.visibilityOf(element));
}
public void explicit_wait_element_to_be_clickable(WebDriver driver,WebElement element,int time_in_milli_seconds) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time_in_milli_seconds));
	wait.until(ExpectedConditions.elementToBeClickable(element));
}
public void explicit_wait_title_contains(WebDriver driver,WebElement element,int time_in_milli_seconds) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time_in_milli_seconds));
	wait.until(ExpectedConditions.titleContains("abc"));
}
public void fluent_wait(WebDriver driver,int timeout,int polling_time) {
	FluentWait wait = new FluentWait(driver);
	wait.withTimeout(Duration.ofSeconds(timeout));
	wait.pollingEvery(Duration.ofSeconds(polling_time));
	wait.ignoring(NoSuchElementException.class);
	
}

//METHOD TO SWITCH BETWEEN THE WINDOWS 
public void switch_to_window_by_title(WebDriver driver ,String title) {
	Set<String> all_window_handles= driver.getWindowHandles();
	for(String win: all_window_handles) {
		driver.switchTo().window(win);
		if(driver.getTitle().contains(title)) {
			break;
		}
	}
}

//METHODS FOR ACTIONS CLASS 
//METHODS FOR MOUSE ACTIONS 
public void double_click(WebDriver driver ,WebElement webelement) {
	Actions act = new Actions(driver);
	act.doubleClick(webelement).build().perform();
}

public void click_and_hold(WebDriver driver ,WebElement webelement) {
	Actions act = new Actions(driver);
	act.clickAndHold(webelement).build().perform();
}

public void context_click(WebDriver driver ,WebElement webelement) {
	Actions act = new Actions(driver);
	act.contextClick(webelement).build().perform();
}

public void drag_and_drop(WebDriver driver ,WebElement draggable,WebElement droppable) {
	Actions act = new Actions(driver);
	act.dragAndDrop(draggable, droppable).build().perform();
}

public void move_to_element(WebDriver driver,WebElement webelement) {
	Actions act = new Actions(driver);
	act.moveToElement(webelement).build().perform();
}

public void scroll_by_amount(WebDriver driver ,WebElement webelement,int x,int y) {
	Actions act = new Actions(driver);
	act.scrollByAmount(x, y).build().perform();
}
public void scroll_to_element(WebDriver driver ,WebElement webelement) {
	Actions act = new Actions(driver);
	act.scrollToElement(webelement).build().perform();
}

//METHODS FOR KEYBOARD ACTIONS
public void send_keys(WebDriver driver,WebElement webelement,String value ) {
	Actions act = new Actions(driver);
	act.sendKeys(webelement,value).perform();
}


//METHODS FOR SELECT CLASS 
public void select_by_index(WebElement webelement,int index) {
	Select sel = new Select(webelement);
	sel.selectByIndex(index);
}

public void select_by_visible_text(WebElement webelement,String text) {
	Select sel = new Select(webelement);
	sel.selectByVisibleText(text);
}

public void select_by_value(WebElement webelement,String value) {
	Select sel = new Select(webelement);
	sel.selectByValue(value);
}

public void deselect_by_index(WebElement webelement,int index) {
	Select sel = new Select(webelement);
	sel.deselectByIndex(index);
}

public void deselect_by_visible_text(WebElement webelement,String text) {
	Select sel = new Select(webelement);
	sel.deselectByVisibleText(text);
}

public void deselect_by_value(WebElement webelement,String value) {
	Select sel = new Select(webelement);
	sel.deselectByValue(value);
}

public void deselectall(WebElement webelement,String value) {
	Select sel = new Select(webelement);
	sel.deselectAll();
}

public WebElement get_first_selected_option(WebElement webelement) {
	Select sel = new Select(webelement);
	return  sel.getFirstSelectedOption();
}

public List<WebElement> get_all_selected_options(WebElement webelement) {
	Select sel = new Select(webelement);
	return sel.getAllSelectedOptions();
}

public List<WebElement> get_options(WebElement webelement) {
	Select sel = new Select(webelement);
	return sel.getOptions();
}

public boolean is_multiple(WebElement webelement) {
	Select sel = new Select(webelement);
	return sel.isMultiple();
}

//ALERTS 
public void accept_alert(WebDriver driver) {
	Alert alert = driver.switchTo().alert();
	alert.accept();
}
	
public void dismiss_alert(WebDriver driver) {
	Alert alert = driver.switchTo().alert();
	alert.dismiss();
}	

public void get_text_alert(WebDriver driver) {
	Alert alert = driver.switchTo().alert();
	alert.getText();
}
	
//AVOID NOTIFICATIONS FOR CHROME BROWSER
public void avoid_notification_chrome() {
	ChromeOptions settings = new ChromeOptions();
	settings.addArguments("--disable-notifications");
	WebDriver driver = new ChromeDriver(settings);
}
	
//AVOID NOTIFICATIONS FOR EDGE BROWSER
public void avoid_notification_edge() {
	EdgeOptions settings = new EdgeOptions();
	settings.addArguments("--disable-notifications");
	WebDriver driver = new EdgeDriver(settings);
}

//AVOID NOTIFICATIONS FOR FIREFOX BROWSER
public void avoid_notification_firefox() {
FirefoxOptions settings = new FirefoxOptions();
	settings.addArguments("--disable-notifications");
	WebDriver driver = new FirefoxDriver(settings);
}






















}
