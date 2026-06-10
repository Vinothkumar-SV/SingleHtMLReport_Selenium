package com.leafBot.pages;

import com.leafBot.locators.Locator;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

import io.cucumber.java.en.Then;

public class HomePage extends ProjectSpecificMethods {

    public HomePage verifyLoggedName(String logName) {
        reportStep("Verify logged in user name", "pass", false);
        verifyPartialText(getDriver().findElement(Locator.HOME_LOGGEDNAME), logName);
        return this;
    }

    public MyHomePage clickCRMSFA() {
        reportStep("Click CRM/SFA link", "pass", false);
        click(getDriver().findElement(Locator.HOME_CRM_SFA_LINK));
        return new MyHomePage();
    }

    public LoginPage clickLogout() {
        reportStep("Click logout", "pass", false);
        click(getDriver().findElement(Locator.HOME_LOGOUT_BUTTON));
        return new LoginPage();
    }

    @Then("Homepage should be displayed")
    public HomePage verifyHomepage() {
        reportStep("Verify home page is displayed", "pass", false);
        verifyDisplayed(getDriver().findElement(Locator.HOME_LOGGEDNAME));
        return this;
    }

}
