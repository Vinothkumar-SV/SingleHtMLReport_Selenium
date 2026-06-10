package com.leafBot.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.leafBot.pages.FindLeadPage;
import com.leafBot.pages.LoginPage;
import com.leafBot.testng.api.base.ProjectSpecificMethods;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("LeafTaps Automation")
@Feature("Lead Management")
@Story("Delete lead")
public class TC005_DeleteLead extends ProjectSpecificMethods {

    @BeforeTest
    public void setData() {
        testcaseName = "TC005_DeleteLead";
        testDescription = "Delete a Lead - LeafTaps";
        dataSheetName = "TC005";
        category = "Sanity";
        authors = "Hari";
    }

    @Test(dataProvider = "fetchData")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user can delete an existing lead")
    public void deleteLead(String userName, String password, String phoneNum, String errorMsg) {

        String firstResultingLead
                = new LoginPage()
                        .enterUserName(userName)
                        .enterPassword(password)
                        .clickLogin()
                        .clickCRMSFA()
                        .clickLeadLink()
                        .clickFindLead()
                        .clickPhoneTab()
                        .enterPhoneNumberField(phoneNum)
                        .clickFindleadsButton()
                        .getFirstResultingLead();

        new FindLeadPage()
                .clickFirstResultingLead()
                .clickDeleteLeadLink()
                .clickFindLead()
                .enterLeadId(firstResultingLead)
                .clickFindleadsButton()
                .verifyErrorMsg(errorMsg);
    }
}
