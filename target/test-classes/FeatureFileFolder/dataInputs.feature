@smoke
Feature: To validate the Login details
Background:
Given User launch the Browser
@data1
Scenario:User Enter the invalid Email and invalid password


When  User enter the userId and Password
And  User Click the login button
Then User Present in Invalid Credential Page
@data2
Scenario:User Enter the valid Email and valid password


When  User enter the userId and Password to give valid email and password
And  User Click the login button
Then User Present in Invalid Credential Page