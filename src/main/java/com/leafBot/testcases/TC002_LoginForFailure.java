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
@Feature("Authentication")
@Story("Invalid login validation")
public class TC002_LoginForFailure extends ProjectSpecificMethods {

    @BeforeTest
    public void setValues() {

        testcaseName = "Login(Negative)";
        testDescription = "Login for Failure(Negative testCase)";
        authors = "Hari";
        category = "Smoke";
        dataSheetName = "TC002";

    }

    @Test(dataProvider = "fetchData")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify error message for invalid login credentials")
    public void createLeaf(String uName, String pwd, String errMsg) {
        new LoginPage()
                .enterUserName(uName)
                .enterPassword(pwd)
                .clickLogInForFailer()
                .verifyErrorMsg(errMsg);
    }

}


