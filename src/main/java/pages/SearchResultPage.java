package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtils;
import utils.WaitUtils;

public class SearchResultPage {

    WebDriver driver;
    WaitUtils wait;

    By flightsContainer = By.xpath("//div[@class='h-100p mb-10']");
    By flightsListOnward = By.xpath("//div[@class='sc-bdfDLd eaexCG mt-6']/div/div");
    By flightsListReturn = By.xpath("(//div[@class='sc-bdfDLd cLAUco flex flex-column w-50p'])[1]/div/div/div");

    public SearchResultPage(WebDriver driver){

        this.driver = driver;
        wait = new WaitUtils(driver);

    }

    public boolean resultsDisplayed(String isRoundTrip){

        wait.visibility(flightsContainer);

        if(isRoundTrip.equals("true")){

            ScreenshotUtils.capture("List of Flights");
            return !driver.findElements(flightsListReturn).isEmpty();

        } else {

            ScreenshotUtils.capture("List of Flights");
            return !driver.findElements(flightsListOnward).isEmpty();

        }

    }

}
