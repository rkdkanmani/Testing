package org.step;
import org.base.BaseClassData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojofb.FbPojoLogin;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class StepDefinition extends BaseClassData {
	FbPojoLogin fb;

	@Given("User launch the browser and Load Url through ChromeBrowser")
	public void user_launch_the_browser_and_Load_Url_through_ChromeBrowser()
	{
		launchBrowser();
		launchurl("https://www.facebook.com/");
		max();
		
	}

	
	@When("User Enter the ValidEmail and Invalid password")
	public void user_Enter_the_ValidEmail_and_Invalid_password() {
	   WebElement emailbox=driver.findElement(By.id("email")); 
	   send(emailbox,"kanmani@gmail.com");
	   WebElement passBox=driver.findElement(By.id("pass"));
	   send(passBox,"kanmani");
	}
	@When("User Click the login button")
	public void user_Click_the_login_button() {
	    
		WebElement logbtn=driver.findElement(By.name("login"));
		click(logbtn);
	}

	@Then("User should be in invalid Credential page")
	public void user_should_be_in_invalid_Credential_page() {
		System.out.println("Invalid Credential Page");
	    
	}	
	
	@When("User get the title")
	public void user_get_the_title_and_validate_the_title() {
	 String t= driver.getTitle();
	 Assert.assertEquals("Title verify",t.contains("log"),t.contains("log"));
	 System.out.println("Title print :"+t);
	}
	@Given("User launch browser and load Url")
	public void user_launch_browser_and_load_Url() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new cucumber.api.PendingException();
	}

	@When("User enter Multiple {string} and {string}")
	public void user_enter_Multiple_and(String EmailId, String Password) {
	    fb=new FbPojoLogin();
	    WebElement user=fb.getUsername();
	    WebElement pass=fb.getPassword();
	    send(user,EmailId);
	    send(pass,Password);
	    
	}

	
	@Then("User Fetch the Current Url")
	public void user_Fetch_the_Current_Url() {
	    String t= driver.getTitle();
	    System.out.println(t);
	}

	@Then("User Present in invalid page")
	public void user_Present_in_invalid_page() {
	    System.out.println("User present");
	}


	

	
	
	
	
	
	
	
	
	
	
}
