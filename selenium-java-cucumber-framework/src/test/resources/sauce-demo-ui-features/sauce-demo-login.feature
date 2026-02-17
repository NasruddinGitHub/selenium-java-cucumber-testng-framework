Feature: Validate login functionality
 As a sauce labs users,
 I should be able to login
 So that login should be successful 

  Scenario: Validate that the user is able to login with valid username and valid password
    Given I am on login page
    When I login with valid username and valid password
    Then I should be redirected to products page

  @Negative
  Scenario Outline: Validate that the user is not able to login with invalid ('<username>') username and invalid ('<password>') password
    Given I am on login page
    When I login with '<username>' username and '<password>' password
    Then I should be able to view username and password mismatch error message in login page

    Examples:
      | username       | password      |
      | standard_user1 | secret_sauce1 |
      | standard_user2 | secret_sauce2 |
      | standard_user3 | secret_sauce3 |

      @Negative
      Scenario: Validate that the user is able to view username required error message when login without username
      Given I am on login page
      When I login with '' username and 'secret_sauce' password
      Then I should view username is required error message
      
      @Negative
      Scenario: Validate that the user is able to view password required error message when login without password
      Given I am on login page
      When I login with 'standard_user' username and '' password
      Then I should view password is required error message
      
       @Negative1
      Scenario: Validate that the user is able to view lockedout user error message when login with lockedout user
      Given I am on login page
      When I login with 'locked_out_user' username and 'secret_sauce' password
      Then I should view lockedout user error message
      
