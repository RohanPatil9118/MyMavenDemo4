package bstackdemo.testcases;

import org.testng.annotations.Test;

import bstackdemo.pageobject.indexPage;
import bstackdemo.pageobject.loginPage;
import bstackdemo.pageobject.dashBoard;
import junit.framework.Assert;

public class TC_loginPage extends BaseClass {

	@Test(priority =0)
	public void verifyValidLogin() throws InterruptedException 
	{
		

		indexPage pg = new indexPage(driver);
		pg.clickOnSign();
		logger.info("signin clicked");
		
		Thread.sleep(2000);
		loginPage lg = new loginPage(driver);
		lg.LoginToApp("demouser","testingisfun99");
				
		
		dashBoard lg1 = new dashBoard(driver);
		
		String exp_result="Logout";
		String act_result=lg1.actual_result();
		
		Assert.assertEquals(exp_result, act_result);
		lg1.logout();
	}
	
	
	@Test(priority=1)
	public void verifyBlankLogin() throws InterruptedException
	{
		indexPage pg = new indexPage(driver);
		pg.clickOnSign();
		
	
		loginPage lg = new loginPage(driver);
		lg.clickOnLogin();
		String exp_result="Invalid Username";
		String act_result=lg.actual_result();
		Assert.assertEquals(exp_result, act_result);
		Thread.sleep(2000);
	}
}
