
Feature: Adhoc Designer page validation on the reports
#
#@First
  #Scenario: Default view of Ad Hoc Designer
    #Given Go to Ad Hoc Designer page
    #When Check blocks are displayed on the left side
    #And Check block with button set at the top of the page
    #And Check block of managing Columns and Groups
    #And Click to the button above Filters on the right side
    #Then Click to Custom Filter Expression
    #And Check block of Ad Hoc is preview when view is Table
#
#@Second         
  #Scenario: Manage Ad Hoc Designer
    #Given Open Ad Hoc Designer page
    #When Add data from Fields to Column header(context menu)
    #And Add data from Fields to Column header(double tap)
    #And Add data from Fields to Column header(drag and drop)
    #And Add data from Fields to Groups header(context menu) 
    #And Add data from Fields to Groups header(drag and drop) 
    #And Swap Fields in Columns
    #And Swap Fields in Groups (if there are more than one)
    #And Set Chart in drop-down menu instead of Table
    #And Set Table in drop-down menu instead of Chart
    #And Click dropdown menu with default option Preview & Set No data
    #And Click dropdown menu with default option Preview & Set Full data
    #And Click button (view as gear wheel) with drop-down menu in block of Ad Hocs preview
    #And Set Totals Data in gear wheel drop-down menu in block of Ad Hocs preview
    #And Set Details and Totals in gear wheel drop-down menu in block of Ad Hocs preview
    #And Click on button Create Calculated Field nearby Fields1
    #And Click to button Create Field
    #And Click to button Cancel
    #And Click on button Create Calculated Field nearby Fields2
    #Then Add some function to Formula area & Click to button Validate
    #And Clear Formula area from added function & Add some Field or Measure to area Formula by double-click
    #And Click to SUMMARY CALCULATION tab
    #And Go back to tab FORMULA BUILDER & Enter name of new Field
    #And Clear Formula area & Choose some function from the list and write the expression
    #And Click to button Validate
    #And Click button Create Field
    #And Double-click to created new field
    #And Click on button Create Calculated Measure nearby Calculations
    #And Click to button Create Measure
    #And Click Cancel button
    #And Click on button Create Calculated Measure nearby Calculations2
    #And Add some function to Formula area & Click to button Validate2
    #And Clear Formula area from added function & Add some Field or Measure to area Formula by double-click2
    #And Click to SUMMARY CALCULATION tab2
    #And Go back to tab FORMULA BUILDER & Enter name of new Measure
    #And Clear Formula area from added function & Choose some function from the list and write the expression
    #And Click to button Validate2
    #And Click button Create Measure
    #Then Double-click to created new measure
    #
 #@Third    
    #Scenario: Managing fields using context menu in Ad Hoc Designer
    #Given Open MyReports tab & Edit any adhoc report
    #When Click + button against name of Domain Source in block Fields
    #And Check one of fields is not added to Columns and Groups so, Add field to Columns
    #And Check one of fields is not added to Columns and Groups so, Add field to Groups
    #And Move mouse on any field from list of Fields block and run the context menu
    #Then Click Add as Column on context menu1
    #And Delete Field (previousStep) from Columns Move mouse on any field from list of fields block and run the context menu, Click Add as Group in context menu
    #And Delete Field (previousStep) from Groups Move mouse on any field from list of Fields block and run the context menu, Click Create Filter in context menu
    #And Move mouse on any field from list of Fields block and run the context menu Click Use for sorting
    #And Click Cancel & Move mouse on any field from list and run the context menu
    #And Click Add as Column on context menu2
    #And Delete Field (previousStep) from Columns -> Move mouse on any field (that field is in Groups) from list of "Fields" block and run the context menu, e.g. Room Name -> Click "Add as Group" in context menu
    #And Click Cancel Move mouse on any field (that field isnt on Columns or Groups) from list and run the context menu
    #And Click Add as Column on context menu3
    #And Move mouse on any field (Field is in Groups) from list of Fields block and run the context menu & Click Create Filter in context menu
    #Then Move mouse on any field (field is not in Columns) from list of Fields block and run the context menu, e.g. Title Click Use as measure in context menu
 #
 #@Fourth       
    #Scenario: Managing calculations using context menu in Ad Hoc Designer
    #Given Open MyReports tab & Edit any adhoc report2
    #When Click + button against name of Domain Source in block calculations
    #And Check one of Calculations is not added to Columns and Groups so, Add Calculations to Columns
    #And Move mouse on any Calculations from list of Calculations block and run the context menu
    #And Click Add as Column on context menu4
    #And Delete Calculations (previous step) from Columns Move mouse on any Calculations (that Calculations is in Columns) from list of Calculations block and run the context menu, Click Create Filter on context menu
    #And Move mouse on any Calculations (that Calculations is in Columns) from list of Calculations block and run the context menu,Click Use for sorting
    #And Click Cancel Move mouse on any Calculations (that Calculations is not in Columns) from list and run the context menu
    #And Click Add as Column in context menu5
    #Then Move mouse on any Calculations (that Calculations is not in Columns) from list of Calculations block and run the context menu, Click Use as field in context menu
 
 @Five    
    Scenario: Manage tables data using context menu in Ad Hoc Designer
    Given Open MyReports tab & Edit any adhoc report3
    When Move mouse to the first of column and run the context menu
    And Click Use for sorting or Change for sorting (It depends on if the sorting was set early or no)
    And Click Cancel Move mouse to the first of column and run the context menu, Click Add Summary in context menu
    And Move mouse to column from previous step and run the context menu
    And Click Change Summary Calculation
    And Change type Summary Calculation, e.g. Mode
    And Move mouse to column from previous step and run the context menu, Click Remove Summary in context menu
    And Move mouse to first of column and run the context menu Click Change Data Format Change one of the format
    And Move mouse to the first of column and run the context menu, Click Edit Label in context menu
    And Change name of label, e.g from Audit Date to Audit Data UPD and click Submit
    And Move mouse to the first of column and run the context menu, Click Delete Label in context menu
    And Move mouse to the first of column and run the context menu, Audit Date Click Add Label in context menu enter new Name, e.g. Audit date New click Submit
    And Move mouse to the first of column and run the context menu, Click Create Filter in context menu
    And Move mouse to first of column and run the context menu, Click Move Right on context menu
    And Move mouse to column from previous step and run the context menu, Click Move left in context menu
    Then Move mouse to the first of column and run the context menu, Click Remove From Table in context menu
    
   