package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override

    public void onTestFailure(ITestResult result) {

        ScreenshotUtils.capture("FAILED");

    }

    @Override

    public void onTestSuccess(ITestResult result) {

        ScreenshotUtils.capture("PASSED");

    }

}
