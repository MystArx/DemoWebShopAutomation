Feature: Shopping Cart Management

  @cart
  Scenario Outline: Execute shopping cart test case
    Given the user is on the Demo Web Shop
    When the cart test case "<TestCaseID>" is executed

    Examples:
      | TestCaseID    |
      | TC-CART-001   |
      | TC-CART-002   |
      | TC-CART-003   |
      | TC-CART-004   |
      | TC-CART-005   |
      | TC-CART-006   |
      | TC-CART-007   |
      | TC-CART-008   |
      | TC-CART-009   |
      | TC-CART-010   |
      | TC-CART-011   |
      | TC-CART-012   |
      | TC-CART-013   |
      | TC-CART-014   |
      | TC-CART-015   |