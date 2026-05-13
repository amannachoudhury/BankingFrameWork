package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Login_Page extends Base_Page {

	public Login_Page(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//input[@value='Log In']")
    WebElement loginBtn;
    
    @FindBy(how = How.XPATH,using="//a[text()='Log Out']")
    WebElement logoutBtn;
    
    @FindBy(how=How.XPATH,using="//div[@id='showOverview']/h1")   //checking login is success or not
    WebElement overviewHeader;
    
    @FindBy(how=How.XPATH,using="//p[@class='error']")
	WebElement errormsg;
    
    // Validation + Action Method
    public void enterUsername(String user) 
    {
        if(username.isDisplayed() && username.isEnabled()) 
        {
            username.sendKeys(user);
            System.out.println("Username textbox is enabled");
        }
        else 
        {
            System.out.println("Username textbox is NOT enabled");
        }
    }

    public void enterPassword(String pass)
    {
        if(password.isDisplayed() && password.isEnabled())
        {
            password.sendKeys(pass);
            System.out.println("Password textbox is enabled");
        }
        else
        {
            System.out.println("Password textbox is NOT enabled");
        }
    }

    public void clickLogin()
    {
        if(loginBtn.isDisplayed() && loginBtn.isEnabled())
        {
            loginBtn.click();
            System.out.println("Login button is enabled");
        }
        else
        {
            System.out.println("Login button is NOT enabled");
        }
    }
    
    public void clickLogout()
    {
    	if(logoutBtn.isDisplayed() && logoutBtn.isEnabled())
    	{
    		logoutBtn.click();
    		System.out.println("Logout button is enabled");
    	}
    	 else
         {
             System.out.println("Logout button is NOT enabled");
         }
    }
    
    public boolean isLoginSuccess()
    {
        try
        {
            return overviewHeader.isDisplayed();
        }

        catch(Exception e)
        {
            return false;
        }
    }
    
    public String getErrorMessage()
	{
		return errormsg.getText();
	}
		
}
