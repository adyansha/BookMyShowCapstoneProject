package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import hooks.Hooks;
import pages.MovieSearchPage;

public class MovieSearchSteps {

    WebDriver driver = Hooks.getDriver();
    MovieSearchPage moviesPage = new MovieSearchPage(driver);

    @When("user selects the first movie from suggested movies")
    public void user_selects_first_movie() {
        moviesPage.openFirstSuggestedMovie();
    }

    @Then("movie details page should be visible")
    public void verify_movie_details_page() {
        Assert.assertTrue(moviesPage.aboutMovieVisible(), "Movie details section not visible!");
    }

    @Then("movie title must be shown")
    public void verify_movie_title() {
        Assert.assertTrue(moviesPage.movieTitleVisible(), "Movie title not displayed!");
    }

    @Then("movie poster should appear")
    public void verify_movie_poster() {
        Assert.assertTrue(moviesPage.moviePosterVisible(), "Movie poster not visible!");
    }

    @Then("user should be able to book tickets")
    public void verify_booking_button() {
        Assert.assertTrue(moviesPage.canBookTickets(), "Book Tickets button missing!");
    }

    @When("user navigates to Movies tab")
    public void user_navigates_to_movies_tab() {
        moviesPage.goToMoviesTab();
    }

    @When("user clicks on Explore Upcoming Movies")
    public void user_clicks_explore_upcoming_movies() {
        moviesPage.openUpcomingMovies();
    }

    @Then("Now Showing link should be displayed")
    public void verify_now_showing_link() {
        Assert.assertTrue(moviesPage.isNowShowingDisplayed(), "'In Cinemas Near You' link not displayed!");
    }
}
