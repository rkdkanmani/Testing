Feature: To validate the Login function for FB

  Scenario Outline:User Enter the Multiple UserName and Password

    Given User launch the browser and Load Url through ChromeBrowser
    When User enter Multiple "<userName>" and "<password>"
    And User Click the login button
    Then User Fetch the Current Url
    And User Present in invalid page

    Examples:
      | userName           | password |
      | java@gmail.com     | 1223     |
      | kanmani@gmail.com  | 4565     |
      | Rajkumar@yahoo.com | 3648     |
