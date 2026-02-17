package pagepckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpenCartBillingdetails {
	
	WebDriver driver;
	@FindBy(id="input-payment-firstname")
	WebElement payfirstname;
	
	@FindBy(id="input-payment-lastname")
	WebElement paylastname;
	
	@FindBy(id="input-payment-company")
	WebElement paycompany;
	
	@FindBy(id="input-payment-address-1")
	WebElement payaddress1;
	
	@FindBy(id="input-payment-address-2")
	WebElement payaddress2;
	
	@FindBy(id="button-payment-address")
	WebElement contbtn;
	
	@FindBy(id="input-payment-country")
	WebElement paycountry;
	
	@FindBy(id="input-payment-zone")
	WebElement paystate;
	
	@FindBy(xpath="//*[@id=\"collapse-payment-address\"]/div/form/div[1]/label/input")
	WebElement existingaddress;
	
	@FindBy(xpath="/html/body/div[2]/div/div/div/div[2]/div[2]/div/form/div[3]/label/input")
	WebElement newaddress;
	
	@FindBy(id="input-payment-city")
	WebElement paycity;
	
	@FindBy(id="input-payment-postcode")
	WebElement postcode;
	
	public OpenCartBillingdetails(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
		/*public void existingaddress()
		{
			if(!existingaddress.isSelected())
			{
				existingaddress.click();
			}
		}*/
		public void newaddressclick()
		{
			newaddress.click();
		}
		public void setvalues(String FN,String LN,String PA,String PC,String PCD)
		{
			payfirstname.sendKeys(FN);
			paylastname.sendKeys(LN);
			payaddress1.sendKeys(PA);
			payaddress2.sendKeys(PA);
			paycity.sendKeys(PC);
			postcode.sendKeys(PCD);
		}
		
		
		
	public void dropdown()
			{
				Select dropdown=new Select((paycountry));
				dropdown.selectByVisibleText("India");
		    	
			}
			public void dropdown1()
			{
				Select dropdown=new Select((paystate));
				dropdown.selectByVisibleText("Kerala");
			}
			public void continuebutton()
			{
				contbtn.click();
			}
}

