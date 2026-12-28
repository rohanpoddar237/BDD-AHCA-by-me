Feature: Login

@smoke
Scenario: Succesful login with valid Credentials
Given  User Launch Chrome Browser
When User opens URL "https://staging2-cpraedcourse.gitview.net/user/login?version=v2"
And User enter Username as "Test2309" and password as "Test123"
And Click on login
Then page title should be "Dashboard - American Health Care Academy"
And close browser


# for adding comment use -(#) 

#@sanity
#Scenario Outline: Succesful login with valid Credentials DDT
#Given  User Launch Chrome Browser
#When User opens URL "https://staging2-cpraedcourse.gitview.net/user/login?version=v2"
#And User enter Username as "<email>" and password as "<password>"
#And Click on login
#Then page title should be "Dashboard - American Health Care Academy"
#And close browser

#Examples:
#|email|password|
#|Test2309|Test123|
#|rohan237|Rohan@123|






