Feature: getAllMethodsToBeImplemented

  Scenario: An abstract method should be added
    Given FromClassMock "org.agentelf.example" "ParentInterface"
    And has one abstract method "void" "compute" without arguments
    Given FromClassMock "org.agentelf.example" "ChildClass"
    And implements "org.agentelf.example" "ParentInterface"
    When referenceTypeRepo getAllMethodsToBeImplemented for "org.agentelf.example" "ChildClass" is called
    Then result contains exactly one method "compute"