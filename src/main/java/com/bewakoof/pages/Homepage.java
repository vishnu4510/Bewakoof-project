package com.bewakoof.pages;

import javax.xml.xpath.XPath;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[1]/a/img")  WebElement logo;
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/li[1]/div/div/div/div/form/li/input") WebElement searchbar;
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[2]/ul/div") WebElement cartbar;
	@FindBy(xpath = "//div[@data-testid=\"gender-selection-tab-men\"]") WebElement menbutton;
	@FindBy(xpath = "//div[@data-testid=\"gender-selection-tab-women\"]") WebElement womenbutton;
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[1]/a/img") WebElement heading;
	public Homepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements( driver,this);
	}


	public boolean VerifyLogodisplayed() {
		return logo.isDisplayed();
	}
	
	public boolean Verifysearchdisplayed() {
		return searchbar.isDisplayed();
	}
	public boolean VerifyCartbardisplayed() {
		return cartbar.isDisplayed();
	}
	public boolean Verifymenbuttondisplayed() {
		return menbutton.isDisplayed();
	}
	
	public boolean Verifywomenbuttondisplayed() {
		
		return womenbutton.isDisplayed();
		
	}

public boolean Headingdisplayed() {
		
		return heading.isDisplayed();
		
	}

public void Verifysearchproduct(String product) {
	searchbar.sendKeys(product);
	searchbar.sendKeys(Keys.ENTER);
	
}

	


}
