Feature: Shopping Cart Management

  @cart
  @smoke
  Scenario: Add a single product to the shopping cart
    Given the user is on the Demo Web Shop
    When the user adds a product to the shopping cart
    And the user opens the shopping cart
    Then the product should be displayed in the shopping cart