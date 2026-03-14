package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ADDproperty {
	
	   WebDriver driver;
	   WebDriverWait wait;{
	   
	      
	   }
	   @FindBy(xpath="//a[normalize-space()='Add Property']")
	    WebElement addproperty;
		
		@FindBy(id="proptype")
		WebElement propertyfor;
		
		@FindBy(id="listtype")
        WebElement listing;
		
		@FindBy(name="proplabel")
        WebElement propertyinfo;
		
		@FindBy(id="propcategory")
        WebElement category;
		
		@FindBy(name="propcost")
        WebElement expprice;
		
		@FindBy(name="propbeds")
        WebElement beds;
		
		@FindBy(id="propbaths")
        WebElement baths;
		
		@FindBy(id="district")
        WebElement district;
		
		@FindBy(id="proplocation")
        WebElement location;
		
		@FindBy(id="propaddress")
        WebElement addressfield;
		
		@FindBy(id="introlabel")
        WebElement titleadvertisement;
		
		@FindBy(xpath="//*[@id=\"frm_property\"]/div[9]/div/div/ul/li[1]/a/span[2]")
		WebElement textfield;
		
		@FindBy(css = "iframe.wysihtml5-sandbox")
	    WebElement summaryIframe;
			
		@FindBy(name="propoverview")
		WebElement summaryfield;
		
		@FindBy(id="userfile")
		WebElement filechoosen;
		
		@FindBy(id="sub_frmproperty")
		WebElement submitbtn;
		
		@FindBy(xpath = "//img[contains(@class,'avatar') or contains(@src,'user')]")
		WebElement profilePic;
		
		           // CONSTRUCTOR//
		
		public ADDproperty(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        PageFactory.initElements(driver, this);
		}
		
		          //ACTIONS//
		
		public void clickAddproperty()
		{
			 wait.until(ExpectedConditions.elementToBeClickable(addproperty));
			    addproperty.click();

			    // wait for form to appear
			    
			    wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[contains(text(),'Add Property')]")
			    ));	
			
			
			addproperty.click();
		}
		
		
		       //FORM FILLING METHOD//
		
		public void enterPropertyDetails(
	            String type,
	            String list,
	            String info,
	            String cate,
	            String price,
	            String bedcount,
	            String bathcount,
	            String dist,
	            String loc,
	            String addr,
	            String titleText,
	            String summaryText,
	            String file
	    ) throws Exception 
		{
	        selectpropertytype(type);
	        selectlisting(list);
	        propertyinfo.sendKeys(info);
	        selectcategory(cate);
	        expprice.sendKeys(price);
	        beds.sendKeys(bedcount);
	        baths.sendKeys(bathcount);
	        selectdistrict(dist);
	        selectlocation(loc);
	        enterSummaryAndTitle(titleText,summaryText);
	        addressfield.sendKeys(addr);	       
	        filechoosen.sendKeys(file);
	        
	    }
		
		              // DROPDOWN//
		
		public void selectpropertytype(String type)
		{
			Select property = new Select(propertyfor);
			property.selectByVisibleText(type);
		}
		
		public void selectlisting(String list)
		{
			Select propertylisting = new Select(listing);
					propertylisting.selectByVisibleText(list);
		}
		
	    public void selectcategory(String cate)
	    {
	    	Select categorydetails = new Select(category);
	    	       categorydetails.selectByVisibleText(cate);
	    }
	    public void selectdistrict(String dist) throws Exception
	    {
	    	Select districtdetails = new Select(district);
	    	       districtdetails.selectByVisibleText(dist);    
	    	       Thread.sleep(2000);
		}
	    
	    public void selectlocation(String loc)
	    {
	    	Select locationdetails = new Select(location);
	    	    locationdetails.selectByVisibleText(loc);
	    	    
	    }
	    
	               // SUMMARY FIELD & TITLE//
	    
	    public void enterSummaryAndTitle(String titleText, String summaryText) {

	        titleadvertisement.sendKeys(titleText);

	        textfield.click();
	        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(summaryIframe));

	                          // IFRAME//
	        
	        WebElement summaryInsideFrame = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

	        summaryInsideFrame.clear();
	        summaryInsideFrame.sendKeys(summaryText);

	       
	        driver.switchTo().defaultContent();
	    }
	                   //FILE UPLOAD//
	    
	    public void uploadFile(String file) {
	        filechoosen.sendKeys(file);
	    }
	    
	                        // SUBMIT//
	    
		public void clickSubmit( ) {
	        submitbtn.click();
	        String expurl = "https://keralaproperty.in/member/my-property/";
	        wait.until(ExpectedConditions.urlContains(expurl));                  // wait till page loads

	        Assert.assertTrue(driver.getCurrentUrl().contains(expurl), "URL verification failed!");

	        
	    }
}
		
		
		
	
		

