Feature:Testing the login page
Scenario:Try to login with invalid credentials
Given Iam on the login page
When I enter invalid username and password and click the login button
Then stay on the logic page