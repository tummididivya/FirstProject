Feature:

Scenario Outline:: Login functionality with different user tyoes

Given user navigates to the  login page
When I enter "<username>" and "<password>"
Then the login result should be "<url>"

Example:
     |username        |password      |url                                       |
     |standard_user   |secret_sauce  |https://www.saucedemo.com/inventory.html  |
     |standard_user   |123456789     |https://www.saucedemo.com                 |