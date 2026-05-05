package testng;

import org.testng.annotations.Test;

public class testngTest {
	@Test(dataProvider="dataSet",dataProviderClass=DataProviderTest.class)
	public void test(String username ,String password) {
		System.out.println(username  + "====="+password);		
	}
	
}


