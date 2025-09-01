package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import constants.FrameworkConstants;
import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.CitySearchPage;

public class CitySearchSteps {
	
    WebDriver driver = Hooks.getDriver();
    CitySearchPage cityPage = new CitySearchPage(driver);

    @Given("user navigates to the city selection screen")
    public void user_is_on_city_selection_page() {
        driver.get(FrameworkConstants.BASE_URL);
    }

    @When("user searches for {string}")
    public void user_searches_for_city(String cityName) {
        cityPage.enterCityInSearch(cityName);
    }

    @Then("{string} should appear in suggestions")
    public void verify_city_in_suggestions(String expectedCity) {
        Assert.assertTrue(cityPage.isCityListedInSuggestions(expectedCity),"Expected city not found in suggestions: " + expectedCity);
        cityPage.selectFirstSuggestion();
    }

    @Then("error message {string} should be shown")
    public void verify_error_message(String expectedMessage) {
        String actualMessage = cityPage.getErrorMessageText();
        Assert.assertEquals(actualMessage, expectedMessage,"Error message mismatch!");
    }

    @Then("dropdown should display {string}")
    public void verify_dropdown_text(String expectedCity) {
        String dropdownValue = cityPage.getSelectedCityFromDropdown();
        Assert.assertTrue(dropdownValue.contains(expectedCity),"Dropdown text mismatch. Expected: " + expectedCity + " but got: " + dropdownValue);
    }

    @When("user clicks on city icon {string}")
    public void user_clicks_city_icon(String cityIcon) {
        cityPage.selectCityFromIcons(cityIcon);
    }

    @When("user selects option {string}")
    public void user_clicks_view_all(String linkText) {
        cityPage.clickOnViewAllCities();
    }

    @Then("additional cities {string} and {string} should be visible")
    public void verify_cities_in_all_list(String city1, String city2) {
        Assert.assertTrue(cityPage.isCityInAllCitiesList(city1),"City not found in All Cities list: " + city1);
        Assert.assertTrue(cityPage.isCityInAllCitiesList(city2),"City not found in All Cities list: " + city2);
    }

    @Then("ensure {string} and {string} are not listed in popular cities")
    public void verify_not_in_popular(String city1, String city2) {
        Assert.assertFalse(cityPage.isCityInPopularList(city1),"Unexpected city in Popular Cities: " + city1);
        Assert.assertFalse(cityPage.isCityInPopularList(city2),"Unexpected city in Popular Cities: " + city2);
    }
}
