package org.step;
import org.base.BaseClassData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojofb.FbPojoLogin;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataNewAdded extends BaseClassData {
	
	FbPojoLogin fb;

	@Given("User launch the Browser")
	public void user_launch_the_Browser() {
	  launchBrowser();
	  launchurl("https://www.facebook.com/");
	  max();
	}

	@When("User enter the userId and Password")
	public void user_enter_the_userId_and_Password() {
		 WebElement emailbox=driver.findElement(By.id("email")); 
		   send(emailbox,"Diya@gmail.com");
		   WebElement passBox=driver.findElement(By.id("pass"));
		   send(passBox,"Diya");
	}

	@Then("User Present in Invalid Credential Page")
	public void user_Present_in_Invalid_Credential_Page() {
		System.out.println("Invalid page");
	    
	}
	
		
	
	
@When("User enter the userId and Password to give valid email and password")
public void user_enter_the_userId_and_Password_to_give_valid_email_and_password() {
    
	fb=new FbPojoLogin();
	WebElement userEle=fb.getUsername();
	WebElement passEle=fb.getPassword();
	send(userEle, "Rajkumar@gmail.com");
	send(passEle,"Rajkumar");
}
}

