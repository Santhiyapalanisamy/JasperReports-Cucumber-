Feature: Validate the reports page
@First
Scenario: Login with Valid Credentials
    Given User Launch chrome browser
    When User opens URL "https://sqa-stage.trialinteractive.com/Origami/tix/"
    And User enters Email "qa+azoya@ecisys.com"
    And Click on Login user
    And User enters Password "Spring@26"
    And Click on Login 
    And User gets the title of the page1
    Then Page title should be "Sqa-stage Trial Interactive"
    
@Second         
Scenario: Navigate to the reports page
    Given User click on room name
    When User gets the title of the page2
    And Go to Reports page
    Then Select main reports page
    
@Third    
Scenario: Creating Ad Hoc report using AdHoc Template
    Given User Create Ad Hoc report1
    When Click to Create nearby AdHoc Template1
    And Do some changes in Ad Hoc
    And Click to add a title
    And Click icon Save the Ad Hoc View and Save Report
    And Go to the first tab and Open MyReports tab1
    Then Run created Ad Hoc Report
    
@Fourth    
Scenario: Searching data in Fields in Ad-Hoc Designer  
    Given User Create Ad Hoc report2  
    When Click to Create nearby AdHoc Template2
    And Click + button against name of Source on Fields block
    And Enter exist name of data Fields in Search field
    And Clear search field and enter some exist names of data Fields using only lower case
    And Clear search field and enter one exist symbol of data Fields
    And Clear search field and enter non-exist name of data Fields
    And Clear search field and enter some exist names with space of data Fields
    And Clear search field and enter some exist names of data Fields using only Upper case
    And Go to the first tab and Open MyReports tab2
    And Click to Edit nearby report created by user1
    Then Repeat search functionality steps

@Five    
Scenario: Searching data in Calculations in Ad-Hoc Designer  
    Given User Create Ad Hoc report3  
    When Click to Create nearby AdHoc Template3
    And Click + button against name of Source on Calculations block
    And Enter exist name of data Calculations in Search fields
    And Clear search field and enter some exist names of data Calculations using only lower case
    And Clear search field and enter one exist symbol of data Calculations
    And Clear search field and enter non-exist name of data Calculations
    And Clear search field and enter some exist names with space of data Calculations
    And Clear search field and enter some exist names of data Calculations using only Upper case
    And Go to the first tab and Open MyReports tab3
    And Click to Edit nearby report created by user2
    Then Repeat search functionality step
 
@Six    
Scenario: Unable to add Calculations to string Groups
    Given User go to reports page
    When Click to Create/Edit against any Template
    Then Add measures from field Calculations to string Groups

@Seven   
Scenario: Saving report with any symbols in the name
    Given User go to reports
    When Click to Create against any Template4
    And Do some changes on the page
    And Click to save report on save button
    And Write a new name using any symbol
    And Click to save
    And Return to first tab & Refresh Adhoc and Open myreports tab
    Then Open new created report
    
@Eight    
Scenario: Creating Ad Hoc with long Title
    Given User go to reports page1
    When Click to Create against any AdHoc Template on DashBoard
    And Do some changes in Ad Hoc report
    And Click icon Save the Ad Hoc View & Save Report
    And Enter the Data View Name More than Eighty characters
    And Click to save button
    Then Go to Home page for Jasper Reports & Open MyReports tab
    
    

    