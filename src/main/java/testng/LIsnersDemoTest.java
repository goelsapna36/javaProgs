package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.BaseTest;

public class LIsnersDemoTest  extends BaseTest{
	 @Test(retryAnalyzer = common.Retry.class)
	 public void AppLunch() {
		 driver.get("https://www.ebay.com/");
		 Assert.assertTrue(false);
	 }
	

}
