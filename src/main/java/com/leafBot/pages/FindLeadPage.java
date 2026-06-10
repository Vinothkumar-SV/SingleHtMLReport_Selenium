package com.leafBot.pages;

import com.leafBot.locators.Locator;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

public class FindLeadPage extends ProjectSpecificMethods {

    public FindLeadPage enterFirstName(String findFirstName) {
        reportStep("Enter first name in Find Leads", "pass", false);
        clearAndType(getDriver().findElement(Locator.FINDLEAD_FIRSTNAME_FIELD), findFirstName);
        return this;
    }

    public FindLeadPage enterLeadId(String findLeadId) {
        reportStep("Enter lead id in Find Leads", "pass", false);
        clearAndType(getDriver().findElement(Locator.FINDLEAD_LEADID_FIELD), findLeadId);
        return this;
    }

    public FindLeadPage clickFindleadsButton() {
        reportStep("Click Find Leads button", "pass", false);
        click(getDriver().findElement(Locator.FINDLEAD_FINDLEADS_BUTTON));
        return this;
    }

    public String getFirstResultingLead() {
        reportStep("Get first resulting lead id", "pass", false);
        return getElementText(getDriver().findElement(Locator.FINDLEAD_FIRSTRESULTING_LEAD));

    }

    public String getFirstResultingFirstName() throws InterruptedException {
        reportStep("Get first resulting lead first name", "pass", false);
        return getElementText(getDriver().findElement(Locator.FINDLEAD_FIRSTRESULTING_FIRSTNAME));
    }

    public ViewLeadPage clickFirstResultingLead() {
        reportStep("Click first resulting lead", "pass", false);
        click(getDriver().findElement(Locator.FINDLEAD_FIRSTRESULTING_LEAD));
        return new ViewLeadPage();
    }

    public FindLeadPage clickPhoneTab() {
        reportStep("Click phone tab in Find Leads", "pass", false);
        click(getDriver().findElement(Locator.FINDLEAD_PHONE_TAB));
        return this;
    }

    public FindLeadPage clickEmailTab() {
        reportStep("Click email tab in Find Leads", "pass", false);
        click(getDriver().findElement(Locator.FINDLEAD_EMAIL_TAB));
        return this;
    }

    public FindLeadPage enterPhoneNumberField(String phoneNumber) {
        reportStep("Enter phone number in Find Leads", "pass", false);
        clearAndType(getDriver().findElement(Locator.FINDLEAD_PHONENUMBER_FIELD), phoneNumber);
        return this;
    }

    public FindLeadPage enterEmailAddress(String emailAddress) {
        reportStep("Enter email address in Find Leads", "pass", false);
        clearAndType(getDriver().findElement(Locator.FINDLEAD_EMAILADDRESS_FIELD), emailAddress);
        return this;
    }

    public FindLeadPage verifyErrorMsg(String errorMsgValue) {
        reportStep("Verify Find Leads error message", "pass", false);
        verifyPartialText(getDriver().findElement(Locator.FINDLEAD_ERROR_MSG), errorMsgValue);
        return this;
    }

}
