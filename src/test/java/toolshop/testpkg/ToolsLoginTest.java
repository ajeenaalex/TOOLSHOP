package toolshop.testpkg;

import org.testng.annotations.Test;

import Pagepackage.Registrationpage;
import toolshop.basepkg.ToolsBaseClass;
import toolshop.pagepkg.ToolsLogin;
import toolshop.utilitypkg.Excelutiles;

public class ToolsLoginTest extends ToolsBaseClass {
	@Test
	public void verifyToolsLoginTestVerfication() throws InterruptedException {
	test=extent.createTest("Login");
	ToolsLogin m1 = new ToolsLogin(driver);
	Registrationpage r1 = new Registrationpage(driver);
	r1.register();
	Registrationpage rp=new Registrationpage(driver);
	Thread.sleep(1000);
	rp.register();
	ToolsLogin tl=new ToolsLogin(driver);
	tl.verifyDropdown(driver);
	
	
	String xl = "C:\\Users\\Lenovo\\Downloads\\ToolRegister.xlsx";
	String Sheet="Sheet1";
	int rowCount=Excelutiles.getRowCount(xl,Sheet);
	System.out.println(rowCount);
	
	for(int i=1;i<=rowCount;i++) {
	
		int cellCount=Excelutiles.getCellCount(xl, Sheet,i);
		System.out.println("cell count:"+cellCount);
		
		for(int j=0;j<cellCount;j+=11){
			
		String FirstName = Excelutiles.getCellValue(xl, Sheet,i,j);
		System.out.println("FirstName:"+FirstName);
		
		String LastName = Excelutiles.getCellValue(xl, Sheet,i,j+1);
		System.out.println("LastName:"+LastName);
		
		String DOB = Excelutiles.getCellValue(xl, Sheet,i,j+2);
		System.out.println("DOB:"+DOB);
		
		String Street = Excelutiles.getCellValue(xl, Sheet,i,j+3);
		System.out.println("Street:"+Street);
		
		String PostalCode =Excelutiles.getCellValue(xl, Sheet, i, j+4);
		System.out.println("PostalCode:"+PostalCode);
		
		String City = Excelutiles.getCellValue(xl, Sheet, i,j+5);
		System.out.println("City:"+City);
		
		String State = Excelutiles.getCellValue(xl, Sheet, i, j+6);
		System.out.println("State:"+State);
		
		String Phone = Excelutiles.getCellValue(xl, Sheet, i, j+7);
		System.out.println("Phone:"+Phone);
		
		String EmailAddress = Excelutiles.getCellValue(xl, Sheet, i, j+8);
		System.out.println("EnailAddress:"+EmailAddress);
		
		String Password = Excelutiles.getCellValue(xl, Sheet, i, j+9);
		System.out.println("Password:"+Password);
		
		m1.setValues(FirstName,LastName,DOB,Street,PostalCode,City,State,Phone,EmailAddress,Password);
		m1.clickbutton();
		Thread.sleep(1000);
		}
	}
	}
}
	


