Feature: About us page 

Scenario:
Verify about us page

	Given user open "chrome" browser and enter URL "https://tutorialsninja.com/demo/"
	And user click on about us link
	Then verify about us page should be opened