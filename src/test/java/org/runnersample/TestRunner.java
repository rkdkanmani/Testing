package org.runnersample;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\FeatureFileFolder"
	, glue = "org.step",
	dryRun = false,tags= {"@data3"} ,monochrome =true ,plugin= 
{
			
		"pretty",	
		"html:C:\\Users\\hp\\Documents\\CucumberProject\\ReportGeneration\\HTML_Report.html",
        "junit:C:\\Users\\hp\\Documents\\CucumberProject\\ReportGeneration\\JUNIT_Report\\adactjunit.xml",
        "json:C:\\Users\\hp\\Documents\\CucumberProject\\ReportGeneration\\adact.json",
        "rerun:C:\\Users\\hp\\Documents\\CucumberProject\\ReportGeneration\\Rerunfolder\\adactfailed.txt"
        
        
			
			
	})
		
		



public class TestRunner {
	
	@AfterClass
	public static void afterClassReport() {
		
		 JVMReport.jvmReportMehod(System.getProperty("user.dir") + "/target/cucumber.json");
				
	}

}
