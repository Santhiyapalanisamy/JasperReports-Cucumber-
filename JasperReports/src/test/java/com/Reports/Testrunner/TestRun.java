package com.Reports.Testrunner;

//import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
//(features="C:\\Users\\santhiya.palanisamy\\eclipse-workspace\\cucumber\\JasperReports\\src\\test\\resources\\Feature\\Login.feature", 
//glue= "com.Reports.Steps", 

(features="C:\\Users\\santhiya.palanisamy\\eclipse-workspace\\cucumber\\JasperReports\\src\\test\\resources\\Feature\\AdhocDesigner.feature", 
glue= "com.Reports.Steps", 
dryRun=false, 
monochrome=true,
plugin= {"pretty", "html:test-output"})

public class TestRun extends AbstractTestNGCucumberTests{
	
//Run multiple scenario at parallel mode using TestNG
//	@Override
//	@DataProvider(parallel = true)
//	public Object[][] scenarios(){
//		return super.scenarios();
		
//	}
	
}		



