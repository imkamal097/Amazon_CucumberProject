Feature: Clicking three Products
Scenario Outline: Asserting the Name of the Products

Given launch the browser
When enter the "<productname>"
Then assert the "<productname>" by productid
Then Validate it with productname
Examples:
          | productname |
          |  watches    |
          |  shoes      |
          |  laptop     |
 
