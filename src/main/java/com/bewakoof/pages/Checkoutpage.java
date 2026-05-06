package com.bewakoof.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
	
	@FindBy(xpath = "//div[@data-testid=\"cart-link\"]") WebElement checkoutbutton;
	@FindBy(xpath="//button[text()=\"PROCEED\"]") WebElement procced;
	@FindBy(xpath="//button[text()=\"Select Address\"]") WebElement adress;
	@FindBy(xpath = "//span[contains(text(),'Debit & Credit Card')]") WebElement   debit;
	@FindBy(xpath = "//span[contains(text(),\"Wallet\")]") WebElement wallet;
	@FindBy(xpath="//span[contains(text(),\"UPI\")]") WebElement upi;
	@FindBy(xpath = "//span[contains(text(),\"Net banking\")]") WebElement netBanking;
	@FindBy(xpath = "//span[contains(text(),\"Cash On Delivery\")]") WebElement cod;
	@FindBy(xpath = "//label[text()=\"Enter Card Number\"]/following::input[1]") WebElement cardnumber;
	@FindBy(xpath="//label[text()=\"Enter Card Number\"]/following::input[2]") WebElement vaild;
	@FindBy(xpath="//label[text()=\"Enter Card Number\"]/following::input[3]") WebElement cvv;
	@FindBy(xpath = "//label[text()=\"Enter Card Number\"]/following::input[4]") WebElement cardname;
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/div/main/section[2]/div/div/section/div[2]/div/div[2]/div/div[2]/div[4]/button") WebElement buttons;
	 
	 public Checkoutpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 PageFactory.initElements( driver,this);
	}

	 public void clickCheckout() {
		 checkoutbutton.click();
		
		 
	 }
	 
	 public void clickProceed() {
	        procced.click();
	    }
	 
	 public void selectAddress() {
		 adress.click();
	 }
	 
	 public boolean areAllPaymentOptionsVisible() {

		    return debit.isDisplayed() &&
		           wallet.isDisplayed() &&
		           upi.isDisplayed() &&
		           netBanking.isDisplayed() &&
		           cod.isDisplayed();
		}
	
	 public void Enterthecarddetails(String vaildthro,String cvvno,String cardnames) throws InterruptedException {
		
		
		 cardnumber.sendKeys("1234 5563 4456 5678");
		 vaild.sendKeys(vaildthro);
		 cvv.sendKeys(cvvno);
		 cardname.sendKeys(cardnames);
		 buttons.click();
		  
	 }

}
