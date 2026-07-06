package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ScreenshotUtils;
import utils.WaitUtils;

import java.util.List;

public class HomePage {

    WebDriver driver;
    WaitUtils wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtils(driver);

    }

    By from = By.xpath("//input[@placeholder='Where from?']");
    By to = By.xpath("//input[@placeholder='Where to?']");
    By search = By.xpath("//button[contains(.,'Search flights')]");
    By loginPopupCloseButton = By.xpath("(//div[@data-testid='loginPopup']/div/div[2])[1]");
    By datePicker = By.xpath("//div[@data-testid='dateSelectOnward']");
    By daySelector = By.xpath("//div[@class='DayPicker-Body']/div[@class='DayPicker-Week']/div[1]/div");
    By airportSuggestions = By.xpath("//div[@class='dropdown']//ul[@class='airportList']/li");
    By firstAirportSuggestion = By.xpath("(//div[@class='dropdown']//ul[@class='airportList']/li)[1]");
    By roundTripRadioButton = By.xpath("(//div[@class='sc-bdfDLd eXVRiV'])[2]");

    public void enterSource(String city) {

        wait.type(from, city);
        wait.elementsListToBeVisible(airportSuggestions);
        wait.click(firstAirportSuggestion);
        ScreenshotUtils.capture("Source Entered");

    }

    public void enterDestination(String city) {

        wait.type(to, city);
        wait.elementsListToBeVisible(airportSuggestions);
        wait.click(firstAirportSuggestion);
        ScreenshotUtils.capture("Destination Entered");

    }

    public void selectRoundTrip( ) {

        System.out.println("Selecting round trip");
        wait.click(roundTripRadioButton);
        ScreenshotUtils.capture("Round trip selected");

    }



    public void setOnwardDate() {

        selectReturnDate(false);
        ScreenshotUtils.capture("Onward Date Entered");

    }

    public void setReturnDate() {

        selectReturnDate(true);
        ScreenshotUtils.capture("Return Date Entered");

    }

    public void searchFlights() {

        wait.click(search);

    }

    public void closeLoginPopupIfPresent() {

        try {

            wait.visibility(loginPopupCloseButton);

            if (driver.findElement(loginPopupCloseButton).isDisplayed()) {

                wait.click(loginPopupCloseButton);
                ScreenshotUtils.capture("Login Popup Closed");
                System.out.println("Login popup closed successfully.");

            }

        } catch (TimeoutException e) {

            System.out.println("Login popup not displayed.");

        } catch (Exception e) {

            System.out.println("Unable to close login popup: " + e.getMessage());

        }
    }

    private void selectReturnDate(boolean isReturnJourney) {
        List<WebElement> days = driver.findElements(daySelector);

        if (isReturnJourney) {

            for (int i = days.size() - 1; i >= 0; i--) {

                WebElement day = days.get(i);
                String classValue = day.getAttribute("class");

                if (classValue != null && !classValue.contains("disabled")) {

                    day.click();
                    break;

                }
            }
        } else {

            wait.visibility(datePicker);
            wait.click(datePicker);
            // Onward journey: Start from the first element and click the first enabled one
            for (WebElement day : days) {

                String classValue = day.getAttribute("class");

                if (classValue != null && !classValue.contains("disable")) {

                    day.click();
                    break;

                }
            }
        }
    }

}
