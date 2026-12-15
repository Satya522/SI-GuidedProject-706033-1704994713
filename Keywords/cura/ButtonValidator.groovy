package cura

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Reusable helper keywords for validating buttons, checkboxes, and radio controls
 * in the CURA Healthcare Service web application.
 */
class ButtonValidator {

	/**
	 * Verifies that a target button is visible, clickable, and enabled before clicking.
	 */
	@Keyword
	def verifyAndClickButton(TestObject buttonObj, String label, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(buttonObj, timeoutSeconds)
		WebUI.verifyElementVisible(buttonObj)
		WebUI.verifyElementClickable(buttonObj)
		KeywordUtil.logInfo("Verified clickable button: " + label)
		WebUI.click(buttonObj)
	}

	/**
	 * Checks a checkbox only if it is not already checked, then verifies checked state.
	 */
	@Keyword
	def ensureCheckboxChecked(TestObject checkboxObj, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(checkboxObj, timeoutSeconds)
		WebUI.verifyElementClickable(checkboxObj)
		WebUI.check(checkboxObj)
		WebUI.verifyElementChecked(checkboxObj, timeoutSeconds)
	}

	/**
	 * Selects a radio button and confirms it becomes active/checked.
	 */
	@Keyword
	def selectAndVerifyRadio(TestObject radioObj, String programName, int timeoutSeconds = 10) {
		WebUI.waitForElementVisible(radioObj, timeoutSeconds)
		WebUI.verifyElementClickable(radioObj)
		WebUI.click(radioObj)
		WebUI.verifyElementChecked(radioObj, timeoutSeconds)
		KeywordUtil.logInfo("Selected healthcare program radio: " + programName)
	}
}
