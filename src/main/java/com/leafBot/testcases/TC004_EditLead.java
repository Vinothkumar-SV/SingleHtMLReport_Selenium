package com.leafBot.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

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
@Story("Edit lead")
public class TC004_EditLead extends ProjectSpecificMethods {

    @BeforeTest
    public void setData() {
        testcaseName = "TC004_EditLead";
        testDescription = "Edit excisting Lead on LeafTaps";
        dataSheetName = "TC004";
        category = "Sanity";
        authors = "Hari";
    }

    @Test(dataProvider = "fetchData")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify user can edit an existing lead")
    public void editLead(String userName, String password, String f_Name, String updcompanyName) {

        new LoginPage()
                .enterUserName(userName)
                .enterPassword(password)
                .clickLogin()
                .clickCRMSFA()
                .clickLeadLink()
                .clickFindLead()
                .enterFirstName(f_Name)
                .clickFindleadsButton()
                .clickFirstResultingLead()
                .clickEditLeadLink()
                .updateCompanyName(updcompanyName)
                .clickUpdateSubmit()
                .verifyCompanyName(updcompanyName);

    }

}
