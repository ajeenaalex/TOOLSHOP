package toolshop.testpkg;

import org.testng.annotations.Test;

import Pagepackage.Registrationpage;
import toolshop.basepkg.ToolsBaseClass;
import toolshop.pagepkg.ToolsLogin;

public class Registertest extends ToolsBaseClass {
	@Test
	public void verifyRegistration() throws InterruptedException {
		Registrationpage rp=new Registrationpage(driver);
		Thread.sleep(1000);
		rp.register();
		ToolsLogin tl=new ToolsLogin(driver);
		tl.verifyDropdown(driver);
		
		
	}
	

}
