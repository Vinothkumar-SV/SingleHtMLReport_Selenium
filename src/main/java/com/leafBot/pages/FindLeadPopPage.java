package com.leafBot.pages;

import com.leafBot.locators.Locator;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

public class FindLeadPopPage extends ProjectSpecificMethods {

    // Locators
    // ...locators moved to Locator.java...
    public FindLeadPopPage enterFirstName(String findFirstName) {
        reportStep("Enter first name in lead lookup popup", "pass", false);
        clearAndType(getDriver().findElement(Locator.FINDLEADPOP_FIRSTNAME_FIELD), findFirstName);
        return this;
    }

    public FindLeadPopPage clickFindleadsButton() {
        reportStep("Click Find Leads in popup", "pass", false);
        click(getDriver().findElement(Locator.FINDLEADPOP_FINDLEADS_BUTTON));
        return this;
    }

    public String getFirstResultingLead() {
        reportStep("Get first resulting lead from popup", "pass", false);
        switchToWindow(1);
        return getElementText(getDriver().findElement(Locator.FINDLEADPOP_FIRSTRESULTING_LEAD));
    }

    public MergeLeadPage clickResultingLeads() {
        reportStep("Select first resulting lead in popup", "pass", false);
        clickWithNoSnap(getDriver().findElement(Locator.FINDLEADPOP_FIRSTRESULTING_LEAD));
        switchToWindow(0);
        return new MergeLeadPage();
    }
}
