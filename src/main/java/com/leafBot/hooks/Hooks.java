package com.leafBot.hooks;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.leafBot.selenium.api.base.SeleniumBase;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class Hooks extends SeleniumBase {

    @Before
    public void beforeScenario() {

        startApp("chrome", "http://leaftaps.com/opentaps");
    }

    @AfterStep
    public void addScreenshot(Scenario scenario) {

        byte[] screenshot = ((TakesScreenshot) getDriver())
                .getScreenshotAs(OutputType.BYTES);

        Allure.addAttachment(
                scenario.getName(),
                "image/png",
                new ByteArrayInputStream(screenshot),
                ".png"
        );
    }

    @After
    public void afterScenario() {

        close();
    }
}