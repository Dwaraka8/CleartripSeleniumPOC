package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private WebDriverWait wait;

    public WaitUtils(WebDriver driver){

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    public WebElement visibility(By locator){

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    public WebElement clickable(By locator){

        return wait.until(ExpectedConditions.elementToBeClickable(locator));

    }

    public void click(By locator){

        clickable(locator).click();

    }

    public void type(By locator,String value){

        visibility(locator).sendKeys(value);

    }

    public List<WebElement> elementsListToBeVisible(By locator){

       return  wait.until(ExpectedConditions.numberOfElementsToBeMoreThan( locator, 0));

    }

}
