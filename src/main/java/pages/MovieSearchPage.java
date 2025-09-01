package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class MovieSearchPage {

    private WebDriver driver;

    @FindBy(xpath = "//div[contains(@class,'sc-133848s-3')]//a[contains(@class,'ctsexn')]")
    private List<WebElement> suggestedMovies;

    @FindBy(xpath = "//h1[contains(@class,'sc-qswwm9-6')]")
    private WebElement titleMovie;

    @FindBy(xpath = "//section[contains(@class,'sc-bsek5f-0')]")
    private WebElement posterMovie;
    
    @FindBy(xpath = "//h4[text()='About the movie']")
    private WebElement aboutMovie;

    @FindBy(xpath = "//button//span[text()='Book tickets']")
    private WebElement btnBookTickets;

    @FindBy(xpath = "//a[text()='Movies']")
    private WebElement tabMovies;

    @FindBy(xpath = "//a//img[@alt='Coming Soon']")
    private WebElement linkUpcomingMovies;

    @FindBy(xpath = "//img[@alt='Now Showing']")
    private WebElement linkNowShowing;

    public MovieSearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openFirstSuggestedMovie() {
        if (!suggestedMovies.isEmpty()) {
            suggestedMovies.get(0).click();
        } else {
            throw new IllegalStateException("No movies found in Suggested section.");
        }
    }

    public boolean movieTitleVisible() {
        return WaitUtils.waitForVisibility(driver, titleMovie).isDisplayed();
    }

    public boolean moviePosterVisible() {
        return WaitUtils.waitForVisibility(driver, posterMovie).isDisplayed();
    }
    
    public boolean aboutMovieVisible() {
        return WaitUtils.waitForVisibility(driver, aboutMovie).isDisplayed();
    }

    public boolean canBookTickets() {
        return WaitUtils.waitForVisibility(driver, btnBookTickets).isDisplayed();
    }

    public void goToMoviesTab() {
        WaitUtils.waitForClickability(driver, tabMovies).click();
    }

    public void openUpcomingMovies() {
        WaitUtils.waitForClickability(driver, linkUpcomingMovies).click();
    }

    public boolean isNowShowingDisplayed() {
        return WaitUtils.waitForVisibility(driver, linkNowShowing).isDisplayed();
    }
}
