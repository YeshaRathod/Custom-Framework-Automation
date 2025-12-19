Feature: Registration page 

Scenario:
Verify Registration page

	Given user open "chrome" browser and enter URL "https://tutorialsninja.com/demo/"
	When user click on my account link
	And user click on register
	Then verify that registration page should opened
	Then user enter firstname "nisha" 
	Then user enter lastname "rathod"
	Then user enter email "nisha1234@gmail.com"
	Then user enter telephone number "12345"
	Then user enter password for registration "nisha@123"	 
 	Then user enter confirm password "nisha@123"	 
 	Then user agree to privacy policy
 	When user click on continue button
 	Then verify account created page opens
 	And user again click on continue button 
 	Then verify account should created successfully
	 
	 
#Examples:
#|firstname|lastname|email|telephone|password|password_confirm|	 <firstname>  <lastname> <email> <telephone><password> <password_confirm>