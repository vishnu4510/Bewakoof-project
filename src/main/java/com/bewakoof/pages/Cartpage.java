package com.bewakoof.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	@FindBy(xpath = "//button[@data-testid=\"add to bag \"]") WebElement addtocart;
	@FindBy(xpath = "//span[text()=\"shirt\"]") WebElement shirt;
	
	public Cartpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements( driver,this);
	}

	public void clickAddToCart() {
	    addtocart.click();
	    

}
	public void clickshirt() {
		shirt.click();
		
	}
}
