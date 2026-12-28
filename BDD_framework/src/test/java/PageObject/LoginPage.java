package PageObject;

import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//Login page has the webelement and methods
	
	//webdriver  ka local variable banaya
	WebDriver Idriver;
	
	//constructor bnaya same class name se fir pagefactory se driver ko initialize kiya
	public LoginPage(WebDriver rDriver)
	{
		
		Idriver=rDriver;
		PageFactory.initElements(rDriver,this);
	}
	
	//page factory use kiya
	@FindBy(id="username")
	WebElement Username;
	
	@FindBy(id="password")
	WebElement Password;
	
	@FindBy(xpath="//*[@id=\"login_box\"]/div[2]/input")
	WebElement login;
	
	
	public void enterEmail(String emailaddress)
	{
		//explicity wait
		 WebDriverWait wait = new WebDriverWait(Idriver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.elementToBeClickable(Username));
	        
	        Username.sendKeys(emailaddress);	
	}
	
	
	public void enterPassword(String pwd)
	{
		 WebDriverWait wait = new WebDriverWait(Idriver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.elementToBeClickable(Password));

		Password.sendKeys(pwd);	
	}
	
	
	public void  clickOnLogin()
	{
		login.click();
	
	}
	
	

	
	
}
