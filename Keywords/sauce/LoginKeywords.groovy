package sauce

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class LoginKeywords {

	@Keyword
	def openLoginPage() {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl('https://www.saucedemo.com/')
		WebUI.verifyElementPresent(findTestObject('Page_Login/input_Username'), 10)
	}

	@Keyword
	def login(String username, String password) {
		WebUI.setText(findTestObject('Page_Login/input_Username'), username)
		WebUI.setText(findTestObject('Page_Login/input_Password'), password)
		WebUI.click(findTestObject('Page_Login/button_Login'))
	}

	@Keyword
	def assertLoginSuccess() {
		//WebUI.verifyElementPresent(findTestObject('Page_Inventory/lbl_Title'), 10)
		WebUI.verifyMatch(WebUI.getWindowTitle(), 'Swag Labs', false)
	}

	@Keyword
	def assertLoginFailure() {
		WebUI.verifyElementPresent(findTestObject('Page_Login/lbl_Error'), 10)
	}

	@Keyword
	def logoutIfLoggedIn() {
		if(WebUI.verifyElementPresent(findTestObject('Page_Inventory/btn_Menu'),3,com.kms.katalon.core.model.FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Page_Inventory/btn_Menu'))
			WebUI.click(findTestObject('Page_Inventory/btn_Logout'))
		}
		WebUI.closeBrowser()
	}
}
