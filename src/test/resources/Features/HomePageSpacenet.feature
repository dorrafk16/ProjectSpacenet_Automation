Feature: Navigation to a submenu from the home page 
Scenario: Access submenu page from the home page

Given the user accesses the home page
When the user hovers the mouse over "CATÉGORIES" 
And the user hovers the mouse over "Gaming" also the user clicks on the submenu "Setup Gaming"
Then the user is redirected to the submenu page "Setup Gaming"
