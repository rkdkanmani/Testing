package org.step;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass {
	@Before
	public static void bfClassMethodAllScenario() 
	{
		System.out.println("Before Method Start");

	}
@After
public static void afClassMethodAllScenerio() {
	System.out.println("After Hook class End");
}

//1st Annotation

@Before(order = 1)
public void bfMethodAll1Scenario() {
	System.out.println("Before Method Start 1");

}
@After(order = 3)
public void bfMethod4AllScenario() {
	System.out.println("After Method Start 3");

}
//2nd Annotation
@Before(order = 2)
public void bfMethodAll2Scenario() {
	System.out.println("Before Method Start 2");

}
@After(order = 2)
public void bfMethodAll5Scenario() {
	System.out.println("After Method Start 2");

}
	//3rd Annotation
	@Before(order = 3)
	public void bfMethod3AllScenario() {
		System.out.println("Before Method Start 3");

	}
	@After(order = 1)
	public void bfMethodAllScenario() {
		System.out.println("After Method Start 1");

	}
}


