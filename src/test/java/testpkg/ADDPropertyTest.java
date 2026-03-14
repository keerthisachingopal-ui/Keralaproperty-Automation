package testpkg;

import org.testng.annotations.Test;

import basepkg.KPBaseclass;

public class ADDPropertyTest extends KPBaseclass
{
	@Test
	public void addFullProperty() throws Exception 
	{
		test=extent.createTest("ADDpropertyTest");

	    Addproperty.clickAddproperty();

	    Addproperty.enterPropertyDetails(
	            "For Sale",
	            "Regular Listing",
	            "House For Sale",
	            "House",
	            "7500000",
	            "4",
	            "4",
	            "Ernakulam",
	            "Kakkanad",
	            "Vidya Nagar Colony, Near Temple Road, Kakkanad",
	            "Residential house for sale",
	            "1900 Square feet Premium House For Sale",
	            "C:\\Users\\hp\\Desktop\\Luminar\\house\\new-home-design.jpg"
	    );

	    Addproperty.clickSubmit();
	}}