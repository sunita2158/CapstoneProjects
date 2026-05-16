@AllTest
Feature: This fileh holds demo tags scenarios

@Gmail
Scenario:Validate gmail LLink
Given I open Google page "https:/google.co.in"
When I click Gmail
Then I validate Gmail page 
When I close browser

@Image
Scenario: validate Image link
Given  I open Google page "https:/google.co.in"
When I click on Images
Then I validate Image Page
When I close browser

@Adverstising
Scenario: validate advertising link
Given  I open Google page "https:/google.co.in"
When I click on adver
Then I validate adv Page
When I close browser