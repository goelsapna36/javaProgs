package testng;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class SKIPTESTcase {
    boolean dataset = true;   // change to true to PASS skiptest1

    @Test(enabled = false)
    public void skiptest() {
        System.out.println("This test is disabled");
    }

    //  Skip based on condition (REAL PROJECT USE)
    @Test
    public void skiptest1() {
        if (!dataset) {
            throw new SkipException("Skipping because dataset is not available");
        }
        System.out.println("skiptest1 executed successfully");
    }

    //  Force skip intentionally
    @Test
    public void skiptest2() {
        System.out.println("Skipping this test intentionally");
        if(dataset==true) {
        	System.out.println("excute this test case");
        }else {
        	System.out.println("do not excute further steps");
        	 throw new SkipException("do not excute further steps");
        }
    }
}
