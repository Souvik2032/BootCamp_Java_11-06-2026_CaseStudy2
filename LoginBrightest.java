package com.BrightestPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginBrightest {
	WebDriver driver;
	public LoginBrightest(WebDriver driver){
		this.driver=driver;
	}
	@FindBy(name ="email")
	WebElement email;
	
	@FindBy(name ="email2")
	WebElement email2;
	
	@FindBy(name ="password1")
	WebElement password;
	
	@FindBy(name ="password2")
	WebElement password2;
	
	@FindBy(xpath ="//input[@id='id_i_agree']")
	WebElement agree;
	
	@FindBy(xpath ="//button[@aria-label='Create Account']")
	WebElement create;
	
	public void login_Easy(String ename,String ename2, String pass,String pass2) {
		email.sendKeys(ename);
		email2.sendKeys(ename2);
		password.sendKeys(pass);
		password2.sendKeys(pass2);
		agree.click();
		create.click();
	
	}
}
