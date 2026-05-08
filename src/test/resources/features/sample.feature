Feature: SauceDemo End to End Flow

Scenario: User places an order successfully

  Given user is on login page
  When user logs in with valid credentials
  And user adds product to cart
  And user opens the cart
  And user clicks checkout
  And user enters checkout details "John" "Doe" "12345"
  And user finishes the order
  Then order should be placed successfully