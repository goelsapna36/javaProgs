package testng;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class commondatasetup {
	public class suitlevel {
		@BeforeSuite
		public void datasetup() {
			System.out.println("common data setup");
	 		
		}
		@AfterSuite
		public void teardwon() {
			System.out.println("common data close");
	 		
		}

	}


}
