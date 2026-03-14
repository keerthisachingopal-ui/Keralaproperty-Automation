package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KPBaseclass;

public class HomepageTest extends KPBaseclass
{
	
	@Test
	public void titleverification()
	{
		test=extent.createTest("TitleverificationTest");
		String actualtitle = Homepage.titleVerification();
		Assert.assertEquals(actualtitle,"Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property","title mismatched");
		
     
	}
	@Test
	public void myproperty()
	{
		test=extent.createTest("MypropertyTest");
		Login.setvalues("Keerthirlekshmi.official@gmail.com", "sachin123");
		boolean text = Homepage.myproperty();
		Assert.assertTrue(text,"property text not present");
	}
	

}
