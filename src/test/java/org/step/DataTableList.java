package org.step;

import java.util.List;
import java.util.Map;

import org.base.BaseClassData;
import org.openqa.selenium.WebElement;
import org.pojofb.FbPojoLogin;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTableList extends BaseClassData {

	FbPojoLogin fb;
	
	@When("User enter the USENAME and PASSWORD")
	public void user_enter_the_USENAME_and_PASSWORD(io.cucumber.datatable.DataTable dataTable) {
	    fb=new FbPojoLogin();
	    WebElement user=fb.getUsername();
	    WebElement pass=fb.getPassword();
	    
	    List<String> allData=dataTable.asList();
	    String emailDta1=allData.get(0);
	    String passData1=allData.get(3);
	    send(user,emailDta1);
	    send(pass,passData1);
	}
	
	@When("user enter the USERID and PASSWORD")
	public void user_enter_the_USERID_and_PASSWORD(io.cucumber.datatable.DataTable dataTable) 
	{
	    fb=new FbPojoLogin();
	    WebElement emailbox=fb.getUsername();
	    WebElement passbox=fb.getPassword();
	    
	    List<List<String>>allData1=dataTable.asLists();
	    List<String> row=allData1.get(2);
	    String email=row.get(2);
	    
	    List<String> row1=allData1.get(2);
	    String pass=row1.get(3);
	    
	    send(emailbox,email);
	    send(passbox,pass);
	    
	    
	    
			
		
		
	}
	@When("user enter the USER and PASSWORD")
	public void user_enter_the_USER_and_PASSWORD(io.cucumber.datatable.DataTable dataTable) {
	    
		
		fb=new FbPojoLogin();
		WebElement user=fb.getUsername();
		WebElement pass=fb.getPassword();
		List<List<String>> allRowCell = dataTable.asLists();
		List<String> RowTwo = allRowCell.get(1);
		 String emailCell=RowTwo.get(0);
		String passCell=allRowCell.get(2).get(1);
		send(user,emailCell);
		send(pass,passCell);
	}
	@When("User enter the data email and password")
	public void user_enter_the_data_email_and_password(io.cucumber.datatable.DataTable dataTable) {
	    fb=new FbPojoLogin();
	    WebElement user=fb.getUsername();
	    WebElement pass=fb.getPassword();
	    Map<String,String> map=dataTable.asMap(String.class,String.class);
	    String data1= map.get("Username");
	    String data2=map.get("email");
	send(user,data1);
	    send(pass,data2);
	}


}
