Feature: Contact us

Scenario: Enter user details 

Given User Launch Chrome Browser
When User opens URL "https://staging2-cpraedcourse.gitview.net/user/login?version=v2"
And User enter Username as "Test2309" and password as "Test123"
And Click on login
Then Click on ContactUs page
And Enter the Fullname as "test" and emailAddress as "test@cpraedcourse.com" and message as "test"
And Click on send button 
And close browser
