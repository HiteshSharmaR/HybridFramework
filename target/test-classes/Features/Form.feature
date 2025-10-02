Feature: Form Submission

  Scenario: Verify form submission with valid user details
    Given I open the form page "https://testing.qaautomationlabs.com/form.php"
    When I enter into the form fields
      | firstName | middleName | lastName | email                | password  | address            | city      | state       | pinCode |
      | John      | A.         | Doe      | john.doe@email.com   | pass123   | 123 Main Street    | New York  | NY          | 10001   |
      | Jane      | B.         | Smith    | jane.smith@email.com | pass456   | 456 Oak Avenue     | Toronto   | ON          | M5H 2N2 |
      | Alex      | C.         | Brown    | alex.brown@email.com | pass789   | 789 Pine Boulevard | Sydney    | NSW         | 2000    |
    And I press the submit button
    Then I should receive a confirmation that the form was submitted successfully
