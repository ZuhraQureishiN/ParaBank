Feature: Login to ParaBankdemo Site
Background: 
Given  ParaBankdemo site is opened
Scenario: Login with different credentials
When I login with "<username>" and "<password>" 
And click the login button 
Then The login page should be "<result>"
Examples:
| username | password | result | 
| ZuhraQureishi | Zuhra | success |
| Zuhra Qureishi | zuhra | failure | 