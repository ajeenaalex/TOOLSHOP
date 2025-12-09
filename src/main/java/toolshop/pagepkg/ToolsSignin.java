package toolshop.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ToolsSignin {
	WebDriver driver;
	@FindBy(xpath="//a[text()=\"Sign in\"]")
	WebElement signin;
	@FindBy(id="email")
	WebElement email;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(xpath="/html/body/app-root/div/app-login/div/div/div/form/div[3]/input")
	WebElement loginbutton;
	
	public ToolsSignin(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void setValues(String Email,String Password) {
		email.sendKeys(Email);
		password.sendKeys(Password);
	}
	public void clickloginbutton() {
		loginbutton.click();
	}
	public void clicksignin() {
		signin.click();
	}
}
