package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Homepage {
	WebDriver driver;
	@FindBy(xpath="//h2[contains(text(),'My Property')]")
	WebElement KPmyproperty;
	
	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public String titleVerification()
	{
		return driver.getTitle();
	} 
	
	 public boolean myproperty()
	 {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOf(KPmyproperty));
		return  KPmyproperty.isDisplayed();
	 }



}
