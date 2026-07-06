package hooks;

import base.DriverFactory;
import constants.FrameworkConstants;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import pages.HomePage;
import utils.FileManagementUtils;
import utils.ScreenshotUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Hooks {

    private static boolean isCleaned = false;

    @Before
    public void beforeScenario() throws IOException {

        if (!isCleaned) {

            FileManagementUtils.cleanAllureReports();
            isCleaned = true;

        }
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {

            properties.load(fis);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        DriverFactory.initDriver(properties.getProperty("browser").trim().toLowerCase());
        DriverFactory.getDriver().get(FrameworkConstants.URL);
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        homePage.closeLoginPopupIfPresent();

    }

    @After
    public void afterScenario(Scenario scenario) {

        ScreenshotUtils.capture(scenario.getName());
        DriverFactory.quitDriver();

    }

    @AfterAll
    public static void afterAll() {

        try {

            ProcessBuilder generate = new ProcessBuilder(
                    "allure", "generate", "allure-results", "--clean");
            generate.inheritIO();
            Process process = generate.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {

                new ProcessBuilder(
                        "allure", "open", "allure-report")
                        .inheritIO()
                        .start();

            } else {

                System.err.println("Failed to generate Allure report. Exit code: " + exitCode);

            }
        } catch (IOException e) {

            e.printStackTrace();

        } catch (InterruptedException e) {

            throw new RuntimeException(e);

        }
    }

}