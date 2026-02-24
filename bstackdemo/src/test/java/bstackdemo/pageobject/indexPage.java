package bstackdemo.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class indexPage {

	//1 . create object of webdriver
	WebDriver ldriver;
	
	public indexPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	// identify the web Element
	@FindBy(xpath="//span[@id='signin']")
	WebElement SignIn;
	
	// identify action on webelement
	public void clickOnSign() {
		SignIn.click();
	}
}
