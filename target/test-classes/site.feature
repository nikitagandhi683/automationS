Feature:  UI testing for site

	Background:
	Given user launches website

	Scenario:  check complete form
	Then verify form is visible
	Then enter required details
	Then user selects gender and days containing "t"
	#Then user selects gender and days containing "<letter>"

	#Examples:
  	#| letter |
  	#| t      |
  	#| T      |
  	
	And user select country "United States"
	And user select colours
	And user select date "02/12/2026"
	And user select advance date "March" "2026" "15" 
	And user submits the form
	
	Scenario: Validate Alerts
	Then user verify simple alert
	And user verify confirmation alert with accept
	And user verify confirmation alert with dismiss
	And user verify prompt alert with text "Taniya"
	And user verify delayed alert
	
	Scenario: Validate Drag and Drop
    Then user performs drag and drop
    
    Scenario: Validate Slider
	Then user drags the silder
	
	Scenario: Validate Tab
	Then user check wikepedia tab
	
	Scenario: Validate Dynamic Button
	Then user clicks dynamic button once enabled
	
	Scenario: Validate Custom Dropdown
 	Then user selects dropdown element "Item 2" from custom dropdown
 	
 	Scenario: Validate File Upload
    Then user uploads file "C:\\samplefile.txt"
 	
	Scenario: Validate All Links
    Then user validates all links are working
