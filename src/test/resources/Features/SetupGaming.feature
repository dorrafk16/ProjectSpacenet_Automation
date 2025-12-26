Feature: Access the product from the Setup Gaming page

  Scenario: Access a product from the Setup Gaming page
    Given the user accesses the Setup Gaming page
    When they click on the product "Pc De Bureau Gamer Lightgaming Ryzen 3 8Go 256Go SSD GT610 2Go"
    Then the user is redirected to the product page "Pc De Bureau Gamer Lightgaming Ryzen 3 8Go 256Go SSD GT610 2Go"