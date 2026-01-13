package cucumber;  // Make sure this matches your folder name

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class run_class {
    WebDriver driver;

   /* @Given("user is on login page")*/
    @Test(priority = 0)
    public void loginBrowser() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }

    /*@When("user enters username {string}") */  // ✅ correct format
    //@Test()
    @Test(priority = 1,dependsOnMethods = "getData",groups = {"sanity"})


    public void searchFilter(String name) throws InterruptedException {
        WebElement searchBar = driver.findElement(By.cssSelector("textarea.gLFyf"));
        searchBar.sendKeys(name);
        Thread.sleep(1000);
        searchBar.submit();
    }
    @Test(priority = 2)
    /*@Then("login should be successful")*/
    public void assert_Result() {
        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("google") || title.toLowerCase().contains("logesh"),
                "Title verification failed! Title: " + title);
        driver.quit();
    }

    @DataProvider(name="fetchData")
    public Object[][] send() throws InterruptedException {
        return new Object[][] {{"logesh viveganthan"}};

    }
    @Test
    public void getSend() throws InterruptedException {
        searchFilter("amazon.com");
    }
}
