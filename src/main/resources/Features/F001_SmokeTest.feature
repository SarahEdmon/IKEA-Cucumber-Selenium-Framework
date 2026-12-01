Feature: Smoke test feature
  Scenario: user Register to the website
    Given click on login and signup button
    And click on create account button
    When enter first name and last name and email address and password and check privecy policy
    And click on create account button to register
    Then user is registered successfully

  Scenario: user login to the website with registered data
    Given click on login and signup button
    When enter email and password
    And click on login button
    Then user logged in successfully

  Scenario: Verify that the search bar returns relevant product results
    Given website is opened
    When enter search key word and click on search button
    Then all products related with search keyword

  Scenario: Verify that clicking on a product opens the product details page
    Given website is opened
    When click on random product from home page and Ensure the product details in the home page same as in the product page
    Then product details opened sucessfully

  Scenario: Verify that a product can be added to the shopping cart.
    Given Click on a lighting category on the home page and go to Lamps
    When Click on “Add to Bag” button on a random product and Click on the same product and add it to the bag
    Then Ensure the quantity displayed in the bag is two

  Scenario: Verify "Add to Favorite" Button Functionality
    Given website is opened
    When  Add a random product to the favorite and  Click on View button to open the Favorite page
    Then  Ensure the product displayed
    And   Remove the product from the favorite page

  Scenario: Verify User Cannot Place Order Without OTP Verification
    Given website is opened
    When  Add a random product to the bag
    And Go to checkout & fill billing address fields
    And Choose payment method & place order
    Then Ensure OTP message displayed