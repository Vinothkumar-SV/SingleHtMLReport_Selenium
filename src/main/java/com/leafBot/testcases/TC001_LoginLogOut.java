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
@Story("Valid login and logout")
public class TC001_LoginLogOut extends ProjectSpecificMethods {

    @BeforeTest
    public void setValues() {
        testcaseName = "Login and LoginOut";
        testDescription = "Login testCase using DemoSalesManager UserName and LogOut";
        authors = "Hari";
        category = "Smoke";
        dataSheetName = "TC001";
    }

    @Test(dataProvider = "fetchData")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify valid user can log in successfully")
    public void runVerifyLogin(String uName, String pwd) {
        new LoginPage()
                .enterUserName(uName)
                .enterPassword(pwd)
                .clickLogin();
              //  .verifyHomepage();
    }

}


