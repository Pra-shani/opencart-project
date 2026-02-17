package pagepckg;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

    public class OpencartPagepckg {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/i")
	WebElement myaccount;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
	WebElement register;
	
	@FindBy(id="input-firstname")
	WebElement firstname;
	
	
	@FindBy(id="input-lastname")
	WebElement lastname;
	

	
	@FindBy(id="input-telephone")
	WebElement telephone;
	
	@FindBy(id="input-password")
	WebElement password;
	
	@FindBy(id="input-confirm")
	WebElement confirmpassword;
	
	@FindBy(name="newsletter")
	WebElement newsletter;
	
	@FindBy(name="agree")
	WebElement privacypol;
	
	@FindBy(xpath="//*[contains(@id,'content')]/form/div/div/input[2]")
	WebElement continuebutton;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
	WebElement loginlink;
	
	@FindBy(id="input-email")
	WebElement email1;
	
	@FindBy(id="input-password")
	WebElement password1;
	
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/input")
	WebElement loginbtn;
	
	@FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[3]/a")
	WebElement components;
	
	@FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[3]/div/div/ul/li[2]/a")
	WebElement monitors;
	
	@FindBy(xpath="//*[@id=\"search\"]/input")
	WebElement Search;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[1]/div/div[1]/a/img")
	WebElement macBookclick;
	
	@FindBy(id="button-cart")
	WebElement addtocart;
	
	@FindBy(id="cart-total")
	WebElement totalcart;
	
	@FindBy(xpath="//*[@id=\"cart\"]/ul/li[2]/div/p/a[1]/strong")
	WebElement viewcart;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[2]/a")
	WebElement checkout;
	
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
	

	@FindBy(xpath="//*[@id=\"collapse-payment-method\"]/div/div[1]")
	WebElement paymentwarning;
	
	@FindBy(xpath="//*[@id=\"collapse-payment-method\"]/div/div[2]/div/input[1]")
	WebElement checkbox;
	
	@FindBy(id="button-payment-method")
	WebElement cotinuebutton;
	
	@FindBy(xpath="//*[@id=\"collapse-payment-method\"]/div/div[1]")
	WebElement paymentwarning1;
	
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")
	WebElement logoutbtn;
	
	@FindBy(xpath="//*[@id=\"content\"]/div/div/a")
	WebElement logoutcontbtn;
	
	@FindBy(xpath="//*[@id=\"logo\"]/a/img")
	WebElement logo;
	
	@FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[1]/a")
	WebElement desktopmenue;
	
	
	
	
	public  OpencartPagepckg(WebDriver driver)
	
	{
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	public void  myaccount()
	{
		myaccount.click();
	}
	
	public void registerclick() {
		register.click();
	}
	
	public void setvalues(String FN,String LN,String Email,String tel,String pass,String confirmpass)
	{
		firstname.sendKeys(FN);
		lastname.sendKeys(LN);
		telephone.sendKeys(tel);
		password.sendKeys(pass);
	    confirmpassword.sendKeys(confirmpass);
	}
	public void subscribe()
	{
		newsletter.click();
	}
	public void privacypolicy()
	{
		privacypol.click();
	}
	public void continuebtn()
	{
		continuebutton.click();
	}
	
	public void loginlink() {
		loginlink.click();
	}
	
	public void setvalues(String Email, String pass) 
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(email1));
	    email1.clear();
	    email1.sendKeys(Email);
	    password1.clear();
	    password1.sendKeys(pass);
	}

	 
	
	public void loginbtn()
	{
		loginbtn.click();
	}
	
	public void search()
	{
		Search.click();
		Search.sendKeys("macBook",Keys.ENTER);
	}
	
	public void macbookclick()
	{
		macBookclick.click();
	}
	
	public void addtocart()
	{
		addtocart.click();
	} 
	
	public void totalcartclick()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		totalcart.click();
	}
	
	public void viewcart()
	{
		viewcart.click();
	}
	public void checkoutbtn()
	{
		checkout.click();
	}
	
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
	
	public String getPaymentWarningText() {
		return paymentwarning.getText();
	}
	
	public void clickTermscheckbox() {
		if(!checkbox.isSelected()) {
			checkbox.click();
		}
	}
	public void clickcontinue() {
	continuebutton.click();
	}
	
	public void logoutbtn()
	{
		logoutbtn.click();
	}
	public void logoutcontbtn()
	{
		logoutcontbtn.click();
	}

	
	public void screenshot() throws IOException
	{
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\thott\\OneDrive\\Desktop\\screenshotpg.png"));
	}
	
	public void menue() {
		Actions ac=new Actions(driver);
		ac.moveToElement(components);
		ac.click(monitors).perform();
	}
	
	public void titleverify() {
		String exp="Account Login";
		 String act=driver.getTitle();
		 System.out.println(act);
		 Assert.assertEquals(exp,act);
		 System.out.println("Title Verified");
	}
	public void logoverify()
	 {
		 boolean b=logo.isDisplayed();
		 Assert.assertTrue(b);
	 }
	
	public String getdesktopmenue() {
		return desktopmenue.getText();
		
		
	}
	
	}
