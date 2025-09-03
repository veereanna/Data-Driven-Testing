package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// This class is representing the Home WebPage
public class HeaderPage {
	protected WebDriver driver;

	public HeaderPage(WebDriver driver) {
		this.driver = driver;
	}

	// To Store the Locators of Home WebPage
	By loginOrSignUpLinkText = By.xpath("//a[ @href='/login']");
	By productLinkText = By.xpath("//a[ @href='//products']");

	// To Perform Actions on the Home webPage elements
	public void clickOnLoginOrSignUpLink() {
		driver.findElement(loginOrSignUpLinkText).click();
	}

	public void clickOnProductLink() {
		driver.findElement(productLinkText).click();
	}

}
