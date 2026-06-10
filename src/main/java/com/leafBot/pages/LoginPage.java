package com.leafBot.pages;

import com.leafBot.locators.Locator;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;

public class LoginPage extends ProjectSpecificMethods {

    // Locators
    // ...locators moved to Locator.java...
    @Given("Enter the username as {string}")
    public LoginPage enterUserName(String userName) {
     //   reportStep("Enter username", "pass", false);
        clearAndType(getDriver().findElement(Locator.LOGIN_USERNAME_FIELD), userName);
        return this;
    }

    @And("Enter the Password as {string}")
    public LoginPage enterPassword(String password) {
//        reportStep("Enter password", "pass");
        clearAndType(getDriver().findElement(Locator.LOGIN_PASSWORD_FIELD), password);
        return this;
    }

    @When("Click on the Login button")
    public HomePage clickLogin() {
      //  reportStep("Click login button", "pass", false);
        click(getDriver().findElement(Locator.LOGIN_BUTTON));
        return new HomePage();
      //  return this
    }

    public LoginPage clickLogInForFailer() {
        reportStep("Click login to trigger failure", "pass", false);
        click(getDriver().findElement(Locator.LOGIN_ERROR_DIV));
        return this;
    }

    @Given("Verify the error message {string}")
    public LoginPage verifyErrorMsg(String errorMsg) {
        reportStep("Verify login error message", "pass", false);
        verifyPartialText(getDriver().findElement(Locator.LOGIN_ERROR_DIV), errorMsg);
        return this;
    }

}
