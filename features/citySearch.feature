Feature: City Selection Module

Background:
Given user navigates to the city selection screen

@CitySearch1
Scenario Outline: Search using a valid city
When user searches for "<validCity>"
Then "<validCity>" should appear in suggestions
And dropdown should display "<validCity>"
    
Examples:
| validCity |
| Delhi     |
| Mumbai    |

@CitySearch2
Scenario Outline: Search using an invalid city
When user searches for "<invalidCity>"
Then error message "<message>" should be shown
    
Examples:
| invalidCity | message           |
| AbcCity     | No results found. |
| City12      | No results found. |

@CitySearch3
Scenario Outline: Select city directly by icon
When user clicks on city icon "<cityIcon>"
Then dropdown should display "<cityIcon>"
    
Examples:
| cityIcon   |
| Mumbai     |
| Chandigarh |

@CitySearch4
Scenario Outline: Validate all cities list
When user selects option "<textLink>"
Then additional cities "<city1>" and "<city2>" should be visible
And ensure "<city1>" and "<city2>" are not listed in popular cities
  
Examples:
| city1       | city2  | textLink        |
| Yamunanagar | Meerut | View All Cities |
