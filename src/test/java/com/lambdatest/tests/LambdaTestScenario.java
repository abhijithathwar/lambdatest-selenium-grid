package com.lambdatest.tests;

import com.lambdatest.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LambdaTestScenario extends BaseTest {

    @Test
    @Parameters({"browser", "version", "os", "testName"})
    public void testLambdaTestScenario(String browser, String version, String os, String testName) throws Exception {

        setup(browser, version, os, testName);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // 1. Navigate
        driver.get("https://www.lambdatest.com");

        // 2. Explicit wait for DOM
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement exploreIntegrations = wait1.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//a[text()='Explore all Integrations']")
                )
        );

        // Scroll to safe center (below sticky header)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", 
                exploreIntegrations
        );

        ((JavascriptExecutor) driver).executeScript(
        "arguments[0].setAttribute('target','_blank');", exploreIntegrations
        );

        // JS click avoids interception
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", 
                exploreIntegrations
        );


        // 5. Window handles
        Set<String> handles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(handles);

        System.out.println("Window Handles:");
        windowList.forEach(System.out::println);

        // Switch to new tab
        driver.switchTo().window(windowList.get(1));

        // 6. Verify URL
        String expectedURL = "https://www.lambdatest.com/integrations";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        // 7. Scroll to Codeless Automation
        WebElement codelessAutomation = driver.findElement(By.xpath("//h2[text()='Codeless Automation']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", codelessAutomation);

        // 8. Click Testing Whiz link
        WebElement testingWhiz = driver.findElement(By.linkText("INTEGRATE TESTING WHIZ WITH LAMBDATEST"));
        testingWhiz.click();

        // 9. Verify title
        wait.until(ExpectedConditions.titleContains("TestingWhiz"));
        By testingWhizHeader = By.xpath("//h1[text()='TestingWhiz Integration With LambdaTest']");

        WebElement header = wait.until(
        ExpectedConditions.visibilityOfElementLocated(testingWhizHeader)
        );

        Assert.assertEquals(
        header.getText().trim(),
        "TestingWhiz Integration With LambdaTest",
        "TestingWhiz integration page H1 text mismatch"
        );

        // 10. Close current window
        driver.close();

        // Switch back
        driver.switchTo().window(windowList.get(0));

        // 11. Print window count
        System.out.println("Current Window Count: " + driver.getWindowHandles().size());

        // 12. Navigate to blog
        driver.get("https://www.lambdatest.com/blog");

        // 13. Click Community
        WebElement community = driver.findElement(By.partialLinkText("Community"));
        community.click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://community.lambdatest.com/");

        // 14. Close browser
        driver.quit();
    }
}
