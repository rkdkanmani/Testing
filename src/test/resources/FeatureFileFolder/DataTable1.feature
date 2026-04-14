Feature: To validate the Multiple Datatable Login function
Background:
Given User launch the Browser
@data3
Scenario:User Enter the emailiD and invalid Password in tag
When  User enter the USENAME and PASSWORD
|javadata1@123|java12@yahoo|Rajkumar|Kanmani|
And User Click the login button
Then User should be in invalid Credential page

@data4
Scenario: user enter the UserName and Password from datatable2
When user enter the USER and PASSWORD
|kanmani@gmail.com|Rajkumar@yahoo.com|Diya@gmail.com|rr123@gmail.com|
|JJ843@gmail.com|priya@yahoo.com|Raci@yahoo.com|hhf@123|
|iudh@gmail.com|selenium@gmail.com|java@gmail.com|manual.gmail.com|
And User Click the login button
Then User should be in invalid Credential page

