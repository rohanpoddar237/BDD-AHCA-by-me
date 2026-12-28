package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ContactUs {

	
	//webdriver  ka local variable banaya
	WebDriver Idriver;
	
	//constructor bnaya same class name se fir pagefactory se driver ko initialize kiya
	public ContactUs(WebDriver rDriver)
	{
		
		Idriver=rDriver;
		PageFactory.initElements(rDriver,this);
	}
	
	
	//page factory use kiya locators ke liye
    @FindBy(xpath = "//*[@id='mainmenu_container']/div/ul/li[11]/a")
    WebElement ContactUS;

    @FindBy(id = "contact_name")
    WebElement FullName;
    
    @FindBy(id = "contact_email")
    WebElement Email;
    
    @FindBy(id = "contact_message")
    WebElement msg;
    
    
  
   
	public void  clickOnContactUS()
	{
		
		ContactUS.click();
	
	}	
	public void enterFullName(String FullNam)
	{
	    FullName.clear();
	     FullName.sendKeys(FullNam);	
	}
	
	public void enterEmailaddress(String email)
	{
		Email.clear();
		Email.sendKeys(email);	
	}
	
	public void enterMessage(String message)
	{
	    msg.clear();
	    msg.sendKeys(message);	
	}
	
	
	
}
