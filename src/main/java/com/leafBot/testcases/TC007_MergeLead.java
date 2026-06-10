package com.leafBot.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.leafBot.pages.FindLeadPopPage;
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
@Story("Merge leads")
public class TC007_MergeLead extends ProjectSpecificMethods {

    @BeforeTest
    public void setValues() {
        testcaseName = "TC007_MergeLead";
        testDescription = "Merge two Lead on LeafTaps";
        dataSheetName = "TC007";
        category = "Regression";
        authors = "Hari";
    }

    @Test(dataProvider = "fetchData")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user can merge two leads")
    public void mergeLead(String uName, String pwd, String f_LeadName, String l_LeadName, String errorMsg) {
        String fromLeadId
                = new LoginPage()
                        .enterUserName(uName)
                        .enterPassword(pwd)
                        .clickLogin()
                        .clickCRMSFA()
                        .clickLeadLink()
                        .clickMergeLead()
                        .clickFromLeadLookup()
                        .enterFirstName(f_LeadName)
                        .clickFindleadsButton()
                        .getFirstResultingLead();

        new FindLeadPopPage()
                .clickResultingLeads()
                .clickToLeadLookup()
                .enterFirstName(l_LeadName)
                .clickFindleadsButton()
                .clickResultingLeads()
                .clickMergeButton()
                .clickFindLead()
                .enterLeadId(fromLeadId)
                .clickFindleadsButton()
                .verifyErrorMsg(errorMsg);

    }

}
