package utils;

import java.io.ByteArrayInputStream;
import java.util.UUID;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.remote.UnreachableBrowserException;
import org.testng.annotations.AfterSuite;

import com.leafBot.selenium.api.base.DriverInstance;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import io.qameta.allure.model.Status;
import io.qameta.allure.model.StepResult;

public abstract class Reporter extends DriverInstance {

	public String testcaseName, testDescription, authors, category, dataSheetName, dataFileName, dataFileType,
			excelFileName;
	// ------------------------------------------------------------

	public byte[] takeSnap() {

		try {

			return getDriver().getScreenshotAs(OutputType.BYTES);

		} catch (Exception e) {

			return null;
		}
	}

	// ------------------------------------------------------------

	@Attachment(value = "Step Screenshot", type = "image/png")
	public byte[] attachScreenshot() {

		return takeSnap();
	}

	@Step
	public void reportStep(
	        String desc,
	        String status,
	        boolean bSnap) {

//		0 -> getStackTrace()
//		1 -> currentMethod()
//		2 -> helperMethod()
//		3 -> actualCallerMethod()
		
	    StackTraceElement[] stackTrace =
	            Thread.currentThread().getStackTrace();

	    String className =
	            stackTrace[3].getClassName();

	    String methodName =
	            stackTrace[3].getMethodName();

	    String finalMessage =
	            "Class : " + className +
	            " | Method : " + methodName +
	            " | Step : " + desc;

	    // START STEP

	    String uuid = UUID.randomUUID().toString();

	    Allure.getLifecycle().startStep(
	            uuid,
	            new StepResult().setName(finalMessage)
	    );

	    try {

	        // ATTACH SCREENSHOT INSIDE STEP

	        if (bSnap) {

	            byte[] screenshot = takeSnap();

	            if (screenshot != null) {

	                Allure.getLifecycle().addAttachment(
	                        "Step Screenshot",
	                        "image/png",
	                        "png",
	                        new ByteArrayInputStream(screenshot)
	                );
	            }
	        }

	        // FAIL CASE

	        if (status.equalsIgnoreCase("fail")) {

	            throw new RuntimeException(finalMessage);
	        }

	        Allure.getLifecycle().updateStep(
	                uuid,
	                step -> step.setStatus(Status.PASSED)
	        );

	    } catch (Exception e) {

	        Allure.getLifecycle().updateStep(
	                uuid,
	                step -> step.setStatus(Status.FAILED)
	        );

	        throw e;

	    } finally {

	        // STOP STEP

	        Allure.getLifecycle().stopStep(uuid);
	    }
	}
	// ------------------------------------------------------------

	public void reportStep(String desc, String status) {

		reportStep(desc, status, true);
	}

	// ------------------------------------------------------------

	@AfterSuite(alwaysRun = true)
	public synchronized void endResult() {

		try {

			if (getDriver() != null) {

				getDriver().quit();
			}

		} catch (UnreachableBrowserException e) {

		}
	}
}