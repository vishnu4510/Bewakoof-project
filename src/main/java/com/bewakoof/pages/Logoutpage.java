package com.bewakoof.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logoutpage {
	
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[1]/a/img")  WebElement logos;
	
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div[1]") WebElement myaccount;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div[1]/div/div/div[6]/span") WebElement logout;
	
	public Logoutpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements( driver,this);
	}

	public void verifylogout() throws InterruptedException {
		logos.click();
		myaccount.click();
		Thread.sleep(3000);
	    logout.click();
		
		
		}

}
