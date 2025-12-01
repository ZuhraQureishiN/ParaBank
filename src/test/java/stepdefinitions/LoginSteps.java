package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Utils.DriverManager;

public class LoginSteps {
private final WebDriver driver=DriverManager.getDriver();
private final WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));


	@Given("ParaBankdemo site is opened")
	public void ParaBankdemo_site_is_opened() {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("login-button")));
		
	    System.out.println("test");
	}

	@When("I login with {string} and {string}")
	public void i_login_with_and(String username, String password) {
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
		driver.findElement(By.id("user-name")).clear();
		driver.findElement(By.id("user-name")).sendKeys(username);
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("password")).sendKeys(password);
		System.out.println("username");
	
		
	}
	@And("click the login button")
	public void click_the_login_button() {
		System.out.println(" login button click");
		driver.findElement(By.id("login-button")).click();
	}

	@Then("The login page should be {string}")
	public void the_login_page_should_be (String success) {
		if("success".equalsIgnoreCase(success))
		{
			wait.until(ExpectedConditions.urlContains("Accounts Overview"));
		Assert.assertTrue(driver.getCurrentUrl().contains("Accounts Overview"));
		System.out.println("success");
	}
		else {
			boolean err=wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("error"))));
		
			ExpectedConditions.visibilityOfElementLocated(By.cssSelector("error"));
			Assert.assertTrue(err);
		}
		
		}
	}

