package toolshop.pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Toolsproduct {
	WebDriver driver;
	@FindBy(xpath="/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/a[1]/div[2]/h5")
	WebElement combinationpliers;
	@FindBy(xpath="//*[@id=\"navbarSupportedContent\"]/ul/li[1]/a")
	WebElement home;
	
	
	
	public void ToolsProductPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void clickcombinationpliers() {
		combinationpliers.click();
	}
	public void clickhome() {
		home.click();
	}

}
