package testpckg;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepckg.BaseClass;
import pagepckg.OpencartPagepckg;
import utilities.Excelutilis;


public class TestPckg  extends BaseClass{
	

	
	@Test(priority = 1)
	public void logintest() throws IOException {
		
		OpencartPagepckg ob=new OpencartPagepckg(driver);
		String xl="C:\\Users\\thott\\Downloads\\LoginDataNew.xlsx";
		String sheet="sheet1";
		int rowCount= Excelutilis.getRowCount(xl, sheet);
		
		
		ob.titleverify();
		ob.logoverify();
		
		
		String menuText = ob.getdesktopmenue();
        Assert.assertEquals(menuText, "Desktops");
		
		
		for(int i=1;i<=rowCount;i++)
		{
			String UserName = Excelutilis.getCellvalue(xl, sheet, i, 0);
			System.out.println("email-----------"+UserName);
			String pwd=Excelutilis.getCellvalue(xl, sheet, i, 1);
			System.out.println("Password-----------"+pwd);
			test.info("Trying login with: " + UserName);
			
			ob.myaccount();
			         
			ob.setvalues(UserName,pwd);
			
			ob.loginbtn();
			test.info("Clicked login button");
			
	
	
		   ob.myaccount();
		   ob.loginlink();
		   ob.logoutbtn();
		   ob.logoutcontbtn();
		}
	}
		   
		   @Test(priority = 2)
		    public void registrationTest() throws IOException {
		        OpencartPagepckg ob = new OpencartPagepckg(driver);

		     
		        ob.myaccount();
		        ob.registerclick();
		        
		        
		        ob.setvalues("Prashani", "Thottarath", "prashaniqa01@gmail.com", "9876543210", "Test@123", "Test@123");
		        ob.dropdown();
		        ob.dropdown1();
		        ob.subscribe();
		        ob.privacypolicy();
		        
		        ob.continuebtn();
		        test.pass("Registration completed successfully");
		   
		        
		   } 
		   
		   @Test(priority = 3)
		    public void checkoutTest() throws IOException {
		        OpencartPagepckg ob = new OpencartPagepckg(driver);

		        // Search and add product to cart
		        ob.search();
		        ob.macbookclick();
		        ob.addtocart();
		        ob.totalcartclick();
		        ob.viewcart();

		        // Proceed to checkout
		        ob.checkoutbtn();
		        ob.newaddressclick();
		        
		        // Fill new address
		        ob.setvalues("Prashani", "Thottarath", "123 Street", "CityName", "680001");
		        ob.continuebutton();

		        // Payment section
		        String warning = ob.getPaymentWarningText();
		        test.info("Payment warning message: " + warning);

		        ob.clickTermscheckbox();
		        ob.clickcontinue();

		        // Take screenshot
		        ob.screenshot();
		        test.pass("Checkout completed and screenshot captured");
		        
		        // Logout after checkout
		        ob.myaccount();
		        ob.logoutbtn();
		        ob.logoutcontbtn();
		        
		        
		        
		
		   
		
	}
	
	}
