package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class CitySearchPage {

    private WebDriver driver;
    
    @FindBy(xpath = "//input[@placeholder='Search for your city']")
    private WebElement inputSearchCity;

    @FindBy(xpath = "//div[contains(@class,'sc-5d56x9-0')]//span")
    private List<WebElement> suggestionList;

    @FindBy(xpath = "//div[contains(@class,'sc-fv93km-1')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//li//p")
    private List<WebElement> cityIconsList;

    @FindBy(xpath = "//div[@id='common-header-region']//span")
    private WebElement dropdownSelectedCity;

    @FindBy(xpath = "//p[text()='View All Cities']")
    private WebElement linkViewAllCities;

    @FindBy(xpath = "//li[@class='sc-1a0jimq-0 hhOIxv']")
    private List<WebElement> allCitiesList;

    public CitySearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void enterCityInSearch(String cityName) {
        WaitUtils.waitForVisibility(driver, inputSearchCity).clear();
        inputSearchCity.sendKeys(cityName);
    }

    public boolean isCityListedInSuggestions(String cityName) {
        return suggestionList.stream().anyMatch(city -> city.getText().equalsIgnoreCase(cityName));
    }
    
    public void selectFirstSuggestion() {
        WaitUtils.waitForClickability(driver, suggestionList.get(0)).click();
    }
    
    public String getSelectedCityFromDropdown() {
        return WaitUtils.waitForVisibility(driver, dropdownSelectedCity).getText();
    }

    public String getErrorMessageText() {
        return WaitUtils.waitForVisibility(driver, errorMessage).getText();
    }

    public void selectCityFromIcons(String cityName) {
        cityIconsList.stream().filter(city -> city.getText().equalsIgnoreCase(cityName)).findFirst().ifPresent(WebElement::click);
    }

    public void clickOnViewAllCities() {
        WaitUtils.waitForClickability(driver, linkViewAllCities).click();
    }

    public boolean isCityInAllCitiesList(String cityName) {
        return allCitiesList.stream().anyMatch(city -> city.getText().equalsIgnoreCase(cityName));
    }
    
    public boolean isCityInPopularList(String cityName) {
        return cityIconsList.stream().anyMatch(city -> city.getText().equalsIgnoreCase(cityName));
    }
}
