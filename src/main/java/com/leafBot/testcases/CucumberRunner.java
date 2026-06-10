package com.leafBot.testcases;

import com.leafBot.testng.api.base.ProjectSpecificMethods;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/java/features",
        glue = "com.leafBot.steps",
        monochrome = true,
        		plugin = {
        			    "pretty",
        			    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        			}
     
)
public class CucumberRunner extends ProjectSpecificMethods {

}