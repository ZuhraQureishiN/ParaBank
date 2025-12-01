package stepdefinitions;

import org.openqa.selenium.WebDriver;

import Utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
@Before
public void start()
{
	WebDriver driver=DriverManager.getDriver();
	driver.get("https://parabank.parasoft.com/parabank/overview.htm");
}
@After
public void tearDown()
{
	DriverManager.quitDriver();
}
}
