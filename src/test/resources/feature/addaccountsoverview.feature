Feature: Login to ParaBankdemo Site
Background: 
Given  ParaBankdemo site is opened
When I login with "ZuhraQureishi"and "Zuhra"
And click the login button 
Then The login page should be "success"
