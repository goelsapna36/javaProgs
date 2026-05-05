package testng;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class suitlevel extends commondatasetup {
	@BeforeSuite
	public void Beforeclass() {
		System.out.println("run before class ");
 		
	}
	@AfterSuite
	public void AfterClass() {
		System.out.println("after run before class");
 		
	}

}
