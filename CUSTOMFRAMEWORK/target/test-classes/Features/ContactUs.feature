Feature: Contact us page  

Scenario:
Verify Contact us page

		Given user open "chrome" browser and enter URL "https://tutorialsninja.com/demo/"
		And user click on contact us link
		Then verify contact us page should be opened
		And fill contact us page with enquiry "Hello, I want to know more about website."
		Then submit the contact us form 