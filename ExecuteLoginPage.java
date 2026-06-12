package com.Brightest.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.BrightestPages.LoginBrightest;
import com.Helper.BrowserFactory;


public class ExecuteLoginPage {
	@Test
	public void CheckValidateUser() throws InterruptedException {
		WebDriver driver=BrowserFactory.BrowserOptions("chrome","https://profile.brightest.org/accounts/signup/");
		LoginBrightest login  = PageFactory.initElements(driver, LoginBrightest.class);
		login.login_Easy("souviklayek888","souviklayek888","Qwerty8458@","Qwerty8458@");
	}
}
