package com.bewakoof.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage {
	
	@FindBy(xpath = "//*[@id=\"__next\"]/main/main/header/div/div[2]/div[1]/nav/ul/li[1]/a") WebElement men;
	@FindBy(xpath = "//span[text()=\"shirt\"]") WebElement shirt;
	@FindBy(xpath = "//section[@data-productid=\"product-card-604431\"]") WebElement product;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/div[1]/div/section[2]/div[1]") WebElement productdetaails;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/div[1]/div/section[2]/div[1]/div[1]/span") WebElement producttitle;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/div[1]/div/section[2]/div[1]/div[2]/div[1]/div/div[1]/h3") WebElement productprice;
	@FindBy(xpath = "//button[@data-testid=\"add to bag \"]") WebElement addtocart;
	@FindBy(xpath = "//label[@data-testid=\"size-L\"]") WebElement size;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/div[2]/div/main/div/section[1]/div/div/div/h4") WebElement filter;
	@FindBy(xpath="//*[@id=\"__next\"]/main/main/div[2]/div/main/div/section[2]/div[1]/div[2]/div[1]/div[2]/div") WebElement sort;
	public Productpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements( driver,this);
	}


	public void clickmen() {
		men.click();
		
	}
	public boolean isMenMenuDisplayed() {
	    return men.isDisplayed();  // after selection
	}
	
	public void verifyProductNavigation() {
		shirt.click();
		product.click();
		System.out.println(productdetaails.getText());
	}
	
	public boolean isProductTitleVisible() {
		return producttitle.isDisplayed();
		
	}
	public boolean isProductPriceVisible() {
		return productprice.isDisplayed();
	}
	
	public boolean isAddToCartVisible() {
        return addtocart.isDisplayed();
    }
	
	public void selectSize() {
		size.click();
	}
	public boolean isFilterVisible() {
        return filter.isDisplayed();
    }
	
	  public boolean isSortVisible() {
	        return sort.isDisplayed();
	    }
}
