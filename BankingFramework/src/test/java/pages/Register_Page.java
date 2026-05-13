package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Register_Page extends Base_Page 
{

	public Register_Page(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//a[text()='Register']")
	WebElement registerLink;

	@FindBy(id="customer.firstName")
	WebElement firstName;

	@FindBy(id="customer.lastName")
	WebElement lastName;

	@FindBy(id = "customer.address.street")
	WebElement address;

	@FindBy(id = "customer.address.city")
	WebElement city;

	@FindBy(id = "customer.address.state")
	WebElement state;

	@FindBy(id = "customer.address.zipCode")
	WebElement zip;

	@FindBy(id = "customer.phoneNumber")
	WebElement phone;

	@FindBy(id = "customer.ssn")
	WebElement ssn;

	@FindBy(id = "customer.username")
	WebElement username;

	@FindBy(id = "customer.password")
	WebElement password;

	@FindBy(id = "repeatedPassword")
	WebElement confirmPassword;

	@FindBy(xpath = "//input[@value='Register']")
	WebElement registerBtn;
	
	public void clickRegisterLink()
	{
		if(registerLink.isDisplayed())
		{
			registerLink.click();
			System.out.println("Rgister link is cliked");
        }
        else 
        {
            System.out.println("Rgister link is not cliked");
        }
		
	}
	
	public void enterFirstName(String fname)
	{
		firstName.sendKeys(fname);
	}
	
	public void enterLastName(String lname)
	{
		lastName.sendKeys(lname);
	}
	
	public void enterAddress(String addrss)
	{
		address.sendKeys(addrss);
	}
	
	public void enterCity(String cty)
	{
		city.sendKeys(cty);
	}
	
	public void enterState(String st)
	{
		state.sendKeys(st);
	}
	
	public void enterZipCode(String zipcode)
	{
		zip.sendKeys(zipcode);
	}
	
	public void enterPhNumber(String ph)
	{
		phone.sendKeys(ph);
	}
	
	public void enterSsn(String sn)
	{
		ssn.sendKeys(sn);
	}
	
	public void enterUserName(String usrName)
	{
		username.sendKeys(usrName);
	}
	
	public void enterPassword(String pw)
	{
		password.sendKeys(pw);
	}
	
	public void confirmPassWord(String cpw)
	{
		confirmPassword.sendKeys(cpw);
	}
	
	public void clickregisterBtn()
	{
		registerBtn.click();
	}







}
