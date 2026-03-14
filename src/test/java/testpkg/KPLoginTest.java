package testpkg;


import org.testng.annotations.Test;
import basepkg.KPBaseclass;


public class KPLoginTest extends KPBaseclass 
{
@Test
public void loginverification()
{
	test= extent.createTest("loginverification");
	Login.setvalues("Keerthirlekshmi.official@gmail.com", "sachin123");
	Login.loginClick();

}
}

