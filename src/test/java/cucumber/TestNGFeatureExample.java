package cucumber;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGFeatureExample {
    @Test(priority = 1, groups = {"smoke"})
    public void launchBrowser() {
        System.out.println("Smoke Launching Browser...");
    }

    // 🧩 Depends on launchBrowser
    @Test(priority = 2, dependsOnMethods = "launchBrowser", groups = {"sanity"})
    public void loginTest() {

        System.out.println("Sanity Logging into the Application...");
        Assert.assertTrue(true); // success
    }

    // 🧩 Will run only if loginTest passes
    @Test(priority = 3, dependsOnMethods = "loginTest", groups = {"regression"})
    public void searchTest() {
        System.out.println("Regression Searching for a product...");
    }

    // ⚠️ This test will fail intentionally
    @Test(priority = 4, groups = {"regression"})
    public void addToCartTest() {
        System.out.println("Regression Adding product to cart...");
        //Assert.fail("Product not added!"); // force fail
    }

    // 💥 This test depends on a failed test (will be skipped)
    @Test(priority = 5, dependsOnMethods = "addToCartTest", groups = {"sanity"})
    public void paymentTest() {
        System.out.println("Sanity Processing payment...");
    }

    // 🚫 This test is disabled (ignored)
    @Test(priority = 6, enabled = false)
    public void logoutTest() {
        System.out.println("Logout from application...");
    }
}

