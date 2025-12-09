package toolshop.testpkg;

import org.testng.annotations.Test;

import Pagepackage.Registrationpage;
import toolshop.basepkg.ToolsBaseClass;
import toolshop.pagepkg.ToolsLogin;
import toolshop.pagepkg.ToolsSignin;
import toolshop.pagepkg.Toolsproduct;


public class ToolsProductTest extends ToolsBaseClass {
	@Test
	public void verifyProducts() {
	test=extent.createTest("Product");
	ToolsLogin m1 = new ToolsLogin(driver);
	//Registrationpage r1 = new Registrationpage(driver);
	//Registrationpage rp=new Registrationpage(driver);
	//ToolsLogin tl=new ToolsLogin(driver);
	ToolsSignin s1 = new ToolsSignin(driver);
	Toolsproduct pro = new Toolsproduct();
	s1.clicksignin();
	s1.setValues("abc123@gmail.com","Abc#567*");
	s1.clickloginbutton();
	pro.clickcombinationpliers();
	pro.clickhome();
}
	
	
	
	
	

}
