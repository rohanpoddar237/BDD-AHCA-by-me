package StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import PageObject.ContactUs;
import PageObject.Dashboard;
import PageObject.LoginPage;
import io.cucumber.java.en.*;


//Scenarios outline wo data driven ke liye use hota hai ,1 scenarios se multiple set of data test kar sakte hai.

//Stepdef mapping karta hai feature file and loginclass jisme methods or locators hai
public class StepDef extends BaseClass {

	//hum ne common ko base class me rakha isliye comment kiya neeche
//   public WebDriver driver;
//   
//                                       //##### Imporatant####### 
//   
//   //loginpage ke sab method use kar sakte hai isse
//   public LoginPage loginpg;
//   public Dashboard dashboardpg;
//   public ContactUs Contact;
   
@Given("User Launch Chrome Browser")
public void user_launch_chrome_browser() {
 WebDriverManager.chromedriver().setup();
 // driver=new ChromeDriver(); 
 
  // Headless configuration
  ChromeOptions options = new ChromeOptions();
  
  //remove this(//) for headless mode below- 
 // options.addArguments("--headless=new");
  
  // Create driver AFTER ChromeOptions
  driver = new ChromeDriver(options);
  driver.manage().window().maximize();
  
                                      //##### Imporatant#######      
  
  //  --------- har page ke liye yha par declare karna hoga tabhi wo page open hoga -new obj ko call karte hai
  loginpg =new LoginPage(driver);
  dashboardpg =new Dashboard(driver);
  Contact = new ContactUs(driver);

 
}

//feature file me pehle test cases likhna hai fir run karna hai or jo console me aaye usko paste karna hai yha
@When("User opens URL {string}")
public void user_opens_url(String url) {
	driver.get(url);
}

@When("User enter Username as {string} and password as {string}")
public void user_enter_email_as_and_password_as(String emailadd, String password) {
	
	//loginpg se sab method access kar sakte hai  
	loginpg.enterEmail(emailadd);
	loginpg.enterPassword(password);
}

@When("Click on login")
public void click_on_login() {
	loginpg.clickOnLogin();

}


@Then("page title should be {string}")
public void page_title_should_be(String expectedTitle) {
	String actualTitle=driver.getTitle();
	
	if(actualTitle.equals(expectedTitle))
	{
		Assert.assertTrue(true);
	}
	else
	{
		Assert.assertTrue(false);
	}
	
}

@Then("close browser")
public void close_browser() {
 driver.close();
}

/////////////Dashboard ///////////////////
@Then("Verify username should be {string}")
public void verify_username_should_be(String expectedusername) {
	dashboardpg.verifyUsername(expectedusername);

}

@Then("Verify Course Name should be {string}")
public void verify_course_name_should_be(String expectedCoursename) {
    //Calls the verifyCoursename() method from your Dashboard Page Class.
    //It passes the expected course name to that method.
	
	dashboardpg.verifyCoursename(expectedCoursename);
}
/*
Understand the complete execution flow-->
1. Feature File
First Aid Course

Passes expectedCoursename

2. Step Definition
dashboardpg.verifyCoursename(expectedCoursename)

Calls Page Class method

3. Dashboard Page Class
Firstaidcoursename.getText()

Compares actual and expected
*/

//-------------------------ContactUS------------

@Then("Click on ContactUs page")
public void click_on_contact_us_page() {
	Contact.clickOnContactUS();
	
}

@Then("Enter the Fullname as {string} and emailAddress as {string} and message as {string}")
public void enter_the_fullname_as_and_email_address_as_and_message_as(String FullNam, String email, String message) {

	Contact.enterFullName(FullNam);
	Contact.enterEmailaddress(email);
	Contact.enterMessage(message);
	
	
}

@Then("Click on send button")
public void click_on_send_button() {
 
}



}
