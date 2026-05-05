package testng;

import org.testng.Assert;
import org.testng.annotations.Test;
@Test(groups="user-registration")
public class Groups {
	@Test(priority = 1,groups="regression")
    public void aloginTest() {
        System.out.println("regression");
    }

    // Second test → logout
    @Test(priority = 2,groups="regression")
    public void blogoutTest() {
        System.out.println("regression 1");
        Assert.assertTrue(false);
    }
    @Test(groups={"regression","smoke"})
    public void aloginTest1() {
        System.out.println("regression and smoke");
    }

    // Second test → logout
    @Test(groups="smoke")
    public void blogoutTest2() {
        System.out.println("smoke");
    }


}
