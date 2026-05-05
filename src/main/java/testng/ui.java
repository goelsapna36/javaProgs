package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ui {
    // Runs once **before all tests**
    @BeforeTest
    public void setup() {
        System.out.println("Open Browser and Navigate to Website");
    }

    // Runs **before each test**
    @BeforeMethod
    public void connectDB() {
        System.out.println("Connect to Database");
    }

    // First test → login
    @Test(priority = 1,groups="regression")
    public void loginTest() {
        System.out.println("Perform Login Test");
    }

    // Second test → logout
    @Test(priority = 2)
    public void logoutTest() {
        System.out.println("Perform Logout Test");
    }

    // Runs **after each test**
    @AfterMethod
    public void disconnectDB() {
        System.out.println("Disconnect Database");
    }

    // Runs once **after all tests**
    @AfterTest
    public void tearDown() {
        System.out.println("Close Browser");
        
    }
}
	
