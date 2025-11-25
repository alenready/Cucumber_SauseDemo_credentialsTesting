package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {

	
		
	    WebDriver driver;

	    By loginBtn = By.xpath("//a[text()='Sign in']");
	    By emailField = By.id("email");
	    By passwordField = By.id("password");
	    By submitBtn = By.xpath("//button[@type='submit']");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickLoginButton() {
	        driver.findElement(loginBtn).click();
	    }

	    public void enterEmail(String email) {
	        driver.findElement(emailField).sendKeys(email);
	    }

	    public void enterPassword(String pwd) {
	        driver.findElement(passwordField).sendKeys(pwd);
	    }

	    public void clickSubmit() {
	        driver.findElement(submitBtn).click();
	    }
	}

	
