@sanity
Feature: To validate the Login Functionality fb App

Scenario:User Enter the valid Email and invalid password 
Given User launch the browser and Load Url through ChromeBrowser
When User Enter the ValidEmail and Invalid password
And User get the title
And User Click the login button
Then User should be in invalid Credential page