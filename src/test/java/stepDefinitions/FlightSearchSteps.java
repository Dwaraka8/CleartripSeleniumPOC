package stepDefinitions;

import base.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.SearchResultPage;

public class FlightSearchSteps {

    HomePage home;
    SearchResultPage results;

    @Given("User launches ClearTrip application")
    public void launchApplication() {

        DriverFactory.getDriver()
                .get("https://www.cleartrip.com");
        home = new HomePage(DriverFactory.getDriver());

    }

    @And("User selects {string}")
    public void selectTrip(String isRoundTrip) {

        if (isRoundTrip.equals("true")) {

            System.out.println("Round trip selected");
            home.selectRoundTrip();
            home.setOnwardDate();
            home.setReturnDate();

        } else {

            home.setOnwardDate();

        }
    }

    @When("User enters source as {string}")
    public void source(String city) {

        home.enterSource(city);

    }

    @When("User enters destination as {string}")
    public void destination(String city) {

        home.enterDestination(city);

    }

    @When("User clicks Search Flights")
    public void clickSearch() {

        home.searchFlights();

    }

    @Then("Flight search results should be displayed as per {string}")
    public void verifyResults(String isRoundTrip) {

        results = new SearchResultPage(DriverFactory.getDriver());
        Assert.assertTrue(results.resultsDisplayed(isRoundTrip));

    }

}
