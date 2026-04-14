package org.runnersample;

import java.io.File;
import java.lang.module.Configuration;
import java.util.List;

import net.masterthought.cucumber.ReportBuilder;

import java.util.LinkedList;
public class JVMReport {

	public static void jvmReportMehod(String jsonFile) {
		System.out.println("JVM Report");
		//we are follow the steps
		//C:\Users\hp\Documents\CucumberProject\ReportGeneration\JVM Report
//to reduce file upto project name using one method
		File f= new File(System.getProperty("user.dir")+"\\ReportGeneration\\JVM Report");
	net.masterthought.cucumber.Configuration c= new net.masterthought.cucumber.Configuration(f, "Facebook Application");
		c.addClassifications("Program Language", "Java");
		c.addClassifications("Platform", "Windows");
		c.addClassifications("Version", "Jdk 11");
		c.addClassifications("File", "Cucumber with Junit");
		//List Object creation
		List<String> li = new LinkedList<String>();
		li.add(jsonFile);
		ReportBuilder r = new ReportBuilder(li, c);
		r.generateReports();
	}
	
	
	
}
