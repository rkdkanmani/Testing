Feature: To validate the Multiple Datatable Login function
Background:
Given User launch the Browser
@data3
Scenario:User Enter the emailiD and invalid Password in map
When  User enter the data email and password
|Username|Arafa123|
|password|234544|
|email|selenium123|

And User Click the login button
Then User should be in invalid Credential page
