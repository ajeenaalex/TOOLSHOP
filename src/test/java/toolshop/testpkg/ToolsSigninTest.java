package toolshop.testpkg;

import org.testng.annotations.Test;

import Pagepackage.Registrationpage;
import toolshop.basepkg.ToolsBaseClass;
import toolshop.pagepkg.ToolsLogin;
import toolshop.pagepkg.ToolsSignin;
import toolshop.utilitypkg.Excelutiles;

public class ToolsSigninTest extends ToolsBaseClass {
	@Test
	public void SigninVerify() throws InterruptedException {
		test=extent.createTest("Signin Verification");
		ToolsLogin m1 = new ToolsLogin(driver);
		//Registrationpage r1 = new Registrationpage(driver);
		//r1.register();
		//Registrationpage rp=new Registrationpage(driver);
		//Thread.sleep(1000);
		//rp.register();
		//ToolsLogin tl=new ToolsLogin(driver);
		//tl.verifyDropdown(driver);
		ToolsSignin s1 = new ToolsSignin(driver);
		s1.clicksignin();
		
		String lxl="C:\\Users\\Lenovo\\Downloads\\ToolRegister (3).xlsx";
		String Sheet="Sheet2";
		int rowCount=Excelutiles.getRowCount(lxl, Sheet);
		System.out.println(rowCount);
		
		for(int i=1;i<=rowCount;i++) {
			int cellCount=Excelutiles.getCellCount(lxl, Sheet, i);
			System.out.println(cellCount);
			
			for(int j=0;j<cellCount;j+=2) {
				String Email=Excelutiles.getCellValue(lxl, Sheet, i, j);
				System.out.println(Email);
				String Password=Excelutiles.getCellValue(lxl, Sheet, i,j+1);
				System.out.println(Password);
				
				s1.setValues(Email, Password);
				s1.clickloginbutton();
			}
		}
		
	}

}
