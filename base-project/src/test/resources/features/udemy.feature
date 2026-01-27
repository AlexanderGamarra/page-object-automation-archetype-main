# language: en
@Udemy
  #Udemy Login Features

  Feature: Home - Udemy Academy

    @001
    Scenario: Log In User on Udemy
      Given enter to the main website
      When write username "alexandergiovanni@example.com"
      And write password "examplePassword123"
      Then press the login button