Feature: Product_Assert
Scenario: Ordering the product


 Given Launch the URL
 Then Assert the title and URL of the Page
 When Click on the Today's Deal
 Then Assert the Page Contains title as Deals
 When Click on the first Item of the Today's Deals
 Then Assert the Product Name_One
 Then Go back to Deals Page and click on the second item
 When Assert the Product Name_Two
 Then Close the browser

