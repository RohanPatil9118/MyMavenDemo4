package bstackdemo.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class dashBoard {
	//1. create object of WebDriver
		WebDriver ldriver;
		
		public dashBoard(WebDriver rdriver)
		{
			ldriver = rdriver;
			PageFactory.initElements(rdriver,this);
		}
		
		// identify the webElement 
		@FindBy(xpath="//span[@id='signin']")
		WebElement logout;
		
		public String actual_result()
		{
			String a=logout.getText();
			return a;
		}
		public void logout()
		{
			logout.click();
		}
}
