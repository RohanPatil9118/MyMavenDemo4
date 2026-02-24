package bstackdemo.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {

	//1. create object of WebDriver
	WebDriver ldriver;
	
	public loginPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	// identify the webElement 
	
	@FindBy(xpath="//div[@id='username']")
	WebElement userName;
	
	@FindBy(xpath="//div[@id='password']")
	WebElement password;
	
	@FindBy(id="login-btn")
	WebElement login;
	
	@FindBy(xpath="//h3[text()='Invalid Username']")
	WebElement verify;
	
	//identify the action on webElement
	public void EnterUserName(String username)
	{
		userName.click();
		ldriver.findElement(By.xpath("//div[@id='username']//div[text()='"+ username +"']")).click();
        
	}
	public void Enterpassword(String Password)
	{
		password.click();
		ldriver.findElement(By.xpath("//div[@id='password']//div[text()='"+ Password +"']")).click();
		
	}
	public void clickOnLogin()
	{
		login.click();
	}
	public String actual_result()
	{
		String a=verify.getText();
		return a;
	}
	 
	public void LoginToApp(String username ,String Password)
	{
		EnterUserName(username);
		Enterpassword(Password);
		clickOnLogin();
		
	}
}
//div[text()='demouser']
