package com.lambdatest.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    public void setup(String browser, String version, String os, String testName) throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("browserVersion", version);
        caps.setCapability("platformName", os);

        // ✅ LambdaTest W3C Options
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("user", "YOUR_LAMBDATEST_USERNAME");
        ltOptions.put("accessKey", "YOUR_LAMBDATEST_ACCESS_KEY");
        ltOptions.put("build", "LambdaTest Selenium Grid Assignment");
        ltOptions.put("name", testName);

        // Logs & recordings
        ltOptions.put("network", true);
        ltOptions.put("video", true);
        ltOptions.put("console", true);
        ltOptions.put("visual", true);

        caps.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(
                new URL("https://hub.lambdatest.com/wd/hub"),
                caps
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
