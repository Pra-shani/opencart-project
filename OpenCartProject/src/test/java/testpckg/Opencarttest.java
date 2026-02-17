package testpckg;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import basepckg.BaseClass;
import pagepckg.OpenCartBillingdetails;
import pagepckg.OpenCartHomePge;
import pagepckg.OpenCartLogout;
import pagepckg.OpencartLoginpg;




public class Opencarttest  extends BaseClass{
	
	
	private Object username;
	private int i;
	private Object String;

	@Test
	public void testopencart() {
		
		OpenCartHomePge ob2=new OpenCartHomePge(driver);
		OpenCartBillingdetails ob3=new OpenCartBillingdetails(driver);
		OpenCartLogout ob4=new OpenCartLogout(driver);
		/*ob.setvalues("Prashani", " Tj", "thottarathprashani@gmail.com", "6235496677", "Gsdsnbimp1234","Gsdsnbimp1234");
		ob.subscribe();
		ob.privacypolicy();
		ob.continuebtn();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));*/
		String actualtitle=driver.getTitle();
        System.out.println(actualtitle);
        String exptitle="opencart";	
        if(exptitle.equals(actualtitle)) 
        {
        	System.out.println("Title verification passed");
        }else {
        	System.out.println("Title verification failed");
        	
        	
        }
        String text=driver.getPageSource();
        if(text.contains("Desktops"))
        
        {
        	System.out.println(" Text verification passed");
        }else {
        	System.out.println(" Text verification failed");
        }
       
       
    File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); 
    OpencartLoginpg ob1=new OpencartLoginpg(driver);
    String xl="\"C:\\Users\\thott\\Downloads\\opencart new.xlsx\"";
    String sheet="sheet1";
    int rowcount=Excelutilis(xl, sheet);
	for(int i=1;i<=rowcount;i++)
    
    
    ob1.loginbtn();
    ob2.search();
    ob2.macbookclick();
    ob2.addtocart();
    ob2.totalcartclick();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	ob2.viewcart();
	ob2.checkoutbtn();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	ob4.myaccount();
	ob4.logoutbtn();
	ob4.logoutcontbtn();
	
        
        
        	
        	
		
	}

	private int Excelutilis(java.lang.String xl, java.lang.String sheet) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	
	
	

	}
