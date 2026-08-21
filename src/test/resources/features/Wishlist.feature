Feature: Wishlist Management

  @wishlist
  Scenario Outline: Execute wishlist test case
    Given the user is logged in to the Demo Web Shop
    When the wishlist test case "<TestCaseID>" is executed

    Examples:
      | TestCaseID    |
      | TC-WISH-001   |
      | TC-WISH-002   |
      | TC-WISH-003   |
      | TC-WISH-004   |
      | TC-WISH-005   |
      | TC-WISH-006   |
      | TC-WISH-007   |
      | TC-WISH-008   |
      | TC-WISH-009   |
      | TC-WISH-010   |