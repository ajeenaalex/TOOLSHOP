package toolshop.pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ToolsLogin {
	WebDriver driver;
	@FindBy(id = "first_name")
	WebElement firstname;
	@FindBy(id = "last_name")
	WebElement lastname;
	@FindBy(id = "dob")
	WebElement date_of_birth;
	@FindBy(id = "street")
	WebElement street;
	@FindBy(id = "postal_code")
	WebElement postalcode;
	@FindBy(id = "city")
	WebElement city;
	@FindBy(id = "state")
	WebElement state;
	@FindBy(id = "country")
	WebElement country;
	@FindBy(id = "phone")
	WebElement phone;
	@FindBy(id = "email")
	WebElement email;
	@FindBy(id = "password")
	WebElement password;
	@FindBy(xpath = "/html/body/app-root/div/app-register/div/div/div/form/div/button")
	WebElement registerbutton;
	
	
	
	
	public ToolsLogin(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public void setValues(String FirstName,String LastName,String DOB,String Street,String PostalCode,
			String City,String State,String Phone,String EmailAddress,String Password) {
		String phonevalue=String.valueOf(Phone);
		firstname.sendKeys(FirstName);
		lastname.sendKeys(LastName);
		date_of_birth.sendKeys(DOB);
		street.sendKeys(Street);
		postalcode.sendKeys(PostalCode);
		city.sendKeys(City);
		state.sendKeys(State);
		phone.sendKeys(phonevalue);
		email.sendKeys(EmailAddress);
		password.sendKeys(Password);
	}
	public void clickbutton() {
		registerbutton.click();
		
	}
	
	public void verifyDropdown(WebDriver driver) {
		Select dropdown=new Select(driver.findElement(By.id("country")));
		dropdown.selectByValue("IN");
	}
	

}
