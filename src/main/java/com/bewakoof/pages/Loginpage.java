package com.bewakoof.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	@FindBy(xpath = "//span[text()=\"LOGIN\"]") WebElement login;
	@FindBy(xpath="//input[@placeholder=\"Enter Mobile Number\"]") WebElement mobile;
	@FindBy(xpath = "//input[@value=\"CONTINUE\"]") WebElement button;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div[1]") WebElement myaccount;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div[1]/div/div/div[6]/span") WebElement logout;
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div[1]/div/div/div[2]") WebElement myacclick;
	@FindBy(xpath = "//span[text()=\"My Profile\"]") WebElement editprofile;
	@FindBy(xpath="//span[text()=\"My Orders\"]") WebElement myorder;
	@FindBy(xpath="//span[text()=\"My Addresses\"]") WebElement myadd;
	@FindBy(xpath="//button[text()=\"ADD NEW ADDRESS\"]") WebElement newaddress;
	public Loginpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	public void VerifyLogin(String mobile_number) throws InterruptedException {
		Thread.sleep(5000);
		
		login.click();
		 mobile.clear();     
		mobile.sendKeys(mobile_number);
		
		
	}
	public boolean VerifyContinueButtonEnabled() {
		return button.isEnabled();
		
	}

	
	public void ClickContinue() {
		button.click();
	}
	public void enterMobile(String mobile_number) {
		login.click();
	    mobile.clear();          // clear old value
	    mobile.sendKeys(mobile_number);
	    myaccount.click();
	    logout.click();
	}
	
	public void verifylogout() {
		myaccount.click();
	    logout.click();
		
		
		}
	
	public void verifyloginrealdata(String mobileno) {
         login.click();
         mobile.sendKeys(mobileno);
         button.click();
         

	}
	
	
	public void openMyAccount() throws InterruptedException {
		Thread.sleep(2000);   // wait after navigation
       
		 myaccount.click();
		 myacclick.click();
		
		 
		}
	
	public void verifyorder() {
	    myorder.click();
	}
	public void VerifyMyaccount() {
		editprofile.click();
	}
		
  public void verifyAddressAndAddNew() {
	  myadd.click();
	  newaddress.click();
  }
		
	}



