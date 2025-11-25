package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginSteps {

	
	    WebDriver driver; // Declare WebDriver instance
	    
	    @Given("I open the browser")
	    public void i_open_the_browser() {
	        
	        // Initialize the Chrome browser
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        System.out.println("Browser opened successfully");
	    }
	    
	    @When("user enters {string} and {string}")
	    public void user_enters_and(String username, String password) {
	        // Navigate to Sauce Demo website
	        driver.get("https://www.saucedemo.com/");
	        
	        // Find username and password fields and enter data
	        WebElement usernameField = driver.findElement(By.id("user-name"));
	        WebElement passwordField = driver.findElement(By.id("password"));
	        
	        usernameField.sendKeys(username);
	        passwordField.sendKeys(password);
	        
	        System.out.println("Entered username: " + username + " and password: " + password);
	    }
	    
	    @When("click login button")
	    public void click_login_button() {
	        // Find and click the login button
	        WebElement loginButton = driver.findElement(By.id("login-button"));
	        loginButton.click();
	        
	        System.out.println("Login button clicked");
	    }
	    
	    // Add a Then step to verify the result and close browser
	    @Then("I should be logged in successfully")
	    public void i_should_be_logged_in_successfully() {
	        // Add verification - check if we're on products page
	        try {
	            Thread.sleep(2000); // Small delay to see the result
	            String currentUrl = driver.getCurrentUrl();
	            if (currentUrl.contains("inventory.html")) {
	                System.out.println("SUCCESS: Login successful! On products page.");
	            } else {
	                System.out.println("FAILED: Not on products page. Current URL: " + currentUrl);
	            }
	        } catch (Exception e) {
	            System.out.println("Error during verification: " + e.getMessage());
	        } finally {
	            // Close the browser
	            if (driver != null) {
	                driver.quit();
	                System.out.println("Browser closed");
	            }
	        }
	    }
	}

