package org.runnersample;

import org.step;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="@failed=@Rerun\\failed.txt")

public class TestRerunnerClass {

}
