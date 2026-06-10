package com.leafBot.selenium.listeners;

import org.openqa.selenium.OutputType;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.leafBot.selenium.api.base.DriverInstance;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

public class AllureListener extends DriverInstance implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		saveFailureScreenshot();

		Allure.addAttachment("Failed Method", result.getMethod().getMethodName());

		Allure.addAttachment("Failed Class", result.getTestClass().getName());

		Allure.addAttachment("Exception", result.getThrowable().toString());
	}

	@Attachment(value = "step Screenshot", type = "image/png")
	public byte[] saveFailureScreenshot() {

		return getDriver().getScreenshotAs(OutputType.BYTES);
	}
}