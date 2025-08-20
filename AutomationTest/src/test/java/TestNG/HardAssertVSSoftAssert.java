package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertVSSoftAssert 
{
	@Test
	void HardAssert()
	{
		System.out.println("Printing before HardAssert");
		Assert.assertEquals("ABC", "ABC");
		System.out.println("Printing After HardAssert");
	}
	@Test
	void SoftAssert()
	{
		System.out.println("Printing before SoftAssert");
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("ABC", 123);
		System.out.println("Printing After SoftAssert");
		sa.assertAll();
	}

}
