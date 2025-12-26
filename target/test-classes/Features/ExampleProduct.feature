  Feature: Add a product to the cart from the product page

Scenario: Product in stock is added to the cart
    Given the product page for "Pc De Bureau Gamer Lightgaming Ryzen 3 8Go 256Go SSD GT610 2Go" is displayed and the product is in stock
    When the user clicks on "j'achète"
    Then the user is redirected to the cart page
    And the product "Pc De Bureau Gamer Lightgaming Ryzen 3 8Go 256Go SSD GT610 2Go" is listed in the cart