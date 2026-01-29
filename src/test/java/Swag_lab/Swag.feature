Feature:

  Background:

    Given user is on loginpage
    And wait for 2 second
    When user enter user "username"
    And wait for 2 second
    And user enter "password"
    And wait for 2 second
    And user click login button
    And wait for 2 second
    Then user is on add to cart page verify with "Swag Labs"

    Scenario Outline:
      Given is on homepage
      And wait for 2 second
      When user is click on first product
      And wait for 2 second
      And user is click on second product
      And wait for 2 second
      Then user click on buy button
      And wait for 2 second
      And user is click on checkout button
      And wait for 2 second
      And user enter firstname "<FN>"
      And wait for 2 second
      And user enter lastname "<LN>"
      And wait for 2 second
      And user enter pincode "<pin>"
      And wait for 2 second
      And user click on submit button
      And wait for 2 second
      And user click on finish button
      And wait for 2 second
      And user should visible "<Expected message>"
      And wait for 2 second
      Examples:
      |FN  | LN | pin|Expected message|
      |abc | bc | 123|Thank you for your order!|
     | xt  | uy | 90|Thank you for your order!|
