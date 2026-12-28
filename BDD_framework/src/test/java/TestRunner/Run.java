package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		//####  jo file run karna hai yha aayega - testcases files
		  features = {
			        ".//Features/ContactUs.feature",
			    },
    
   //---link stepdefination folder
    glue = {"StepDefinition"},
    
  //dryRun-"""jab true karenge to sirf console me dekhne ke liye
  //dryRun-"""jab false karenge tab wo actual browser me run hoga wo""""
    dryRun=false,
    //for generate report
    plugin = {"pretty","html:Cucumber-report/cucumber-reports.html"},
    
    //---output readable ho isliye
    monochrome = true
    
  //--- perticular scenarios run karna hai to-- 
    //tags="@sanity"
    
)
public class Run {
    // No code required inside this class
}