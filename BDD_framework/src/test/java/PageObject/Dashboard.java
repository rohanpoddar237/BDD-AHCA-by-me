package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Dashboard {
	
	//webdriver  ka local variable banaya
	WebDriver Idriver;
	
	//constructor bnaya same class name se fir pagefactory se driver ko initialize kiya
	public Dashboard(WebDriver rDriver)
	{
		
		Idriver=rDriver;
		PageFactory.initElements(rDriver,this);
	}
	
	
	
	//page factory use kiya
	@FindBy(css = "h1.title")
	WebElement username;
	
	@FindBy(xpath="//h2[text()='First Aid Course']")
	WebElement Firstaidcoursename;
	
	
	
	public void verifyUsername(String expectedUsername) {

	    String actualUsername = username.getText();

	    if (actualUsername.contains(expectedUsername)) {
	        Assert.assertTrue(true);
	    } else {
	        Assert.assertTrue(false, "Username does not match!");
	    }
	}
	
	
	public void verifyCoursename(String expectedCoursename) {

		//actual course name get karta hai fir fir expected se compare karte hai
	    String actualCoursename = Firstaidcoursename.getText();

	    if (actualCoursename.contains(expectedCoursename)) {
	        Assert.assertTrue(true);
	    } else {
	        Assert.assertTrue(false, "Couse name does not match!");
	    }
	}
	
	
	
	
	
}
