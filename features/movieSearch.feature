Feature: Movies Module Validation

Background:
Given User is on home page and select city "Yamunanagar"

@MovieSearchModule1
Scenario: Validate movie details from suggested section
When user selects the first movie from suggested movies
Then movie details page should be visible
And movie title must be shown
And movie poster should appear
And user should be able to book tickets

@MovieSearchModule2
Scenario: Validate upcoming movies navigation
When user navigates to Movies tab
And user clicks on Explore Upcoming Movies
Then Now Showing link should be displayed
