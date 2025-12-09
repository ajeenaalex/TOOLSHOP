package Pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registrationpage {
	
	WebDriver driver;
	@FindBy(xpath="//a[text()=\"Sign in\"]")
	WebElement signin;
	@FindBy(xpath="//a[text()=\"Register your account\"]")
	WebElement Registeryouraccount;
	
	
	
	public Registrationpage(WebDriver driver) {
		// TODO Auto-generated constructor 
		PageFactory.initElements(driver, this);
	}

	public void register() throws InterruptedException {
		signin.click();
		Thread.sleep(1000);
		Registeryouraccount.click();
		Thread.sleep(1000);
		
	}

}
