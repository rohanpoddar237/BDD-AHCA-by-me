Feature:  Dashboard

#Background common hone wale steps yha likhte hai 

Background: We use common step over here then remove below step
Given User Launch Chrome Browser
When User opens URL "https://staging2-cpraedcourse.gitview.net/user/login?version=v2"
And User enter Username as "Test2309" and password as "Test123"
And Click on login


Scenario: Verify the Username
Then Verify username should be "Welcome, Test Test!"
And close browser

Scenario: Verify the Coursename

Then Verify Course Name should be "First Aid Course"
And close browser