package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPLoginPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement kpusernamefield;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement kpPswdfield;
	
	@FindBy(id="sub_logbtn")
	WebElement kpLoginButton;
	
	public KPLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
public void setvalues(String email, String passwrd)
{
	
	kpusernamefield.sendKeys(email);
	kpPswdfield.sendKeys(passwrd);
}

public void loginClick()
{
	kpLoginButton.click();
}





}
