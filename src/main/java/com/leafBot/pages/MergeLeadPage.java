package com.leafBot.pages;

import com.leafBot.locators.Locator;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

public class MergeLeadPage extends ProjectSpecificMethods {

    public FindLeadPopPage clickFromLeadLookup() {
        reportStep("Click From Lead lookup", "pass", false);
        clickWithNoSnap(getDriver().findElement(Locator.FROM_LEAD_LOOKUP));
        switchToWindow(1);
        return new FindLeadPopPage();
    }

    public FindLeadPopPage clickToLeadLookup() {
        reportStep("Click To Lead lookup", "pass", false);
        clickWithNoSnap(getDriver().findElement(Locator.TO_LEAD_LOOKUP));
        switchToWindow(1);
        return new FindLeadPopPage();
    }

    public ViewLeadPage clickMergeButton() {
        reportStep("Click Merge button and accept alert", "pass", false);
        clickWithNoSnap(getDriver().findElement(Locator.MERGE_BUTTON));
        acceptAlert();
        return new ViewLeadPage();
    }
}
