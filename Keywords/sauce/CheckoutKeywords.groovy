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

public class CheckoutKeywords {
	
	def completeCheckout(String firstName, String lastName, String zip) {
		WebUI.click(findTestObject('Page_Cart/btn_Checkout'))
		WebUI.setText(findTestObject('Page_Checkout/txt_FirstName'), firstName)
		WebUI.setText(findTestObject('Page_Checkout/txt_LastName'), lastName)
		WebUI.setText(findTestObject('Page_Checkout/txt_PostalCode'), zip)
		WebUI.click(findTestObject('Page_Checkout/btn_Continue'))
		WebUI.verifyElementPresent(findTestObject('Page_Checkout/btn_Finish'), 10)
		WebUI.click(findTestObject('Page_Checkout/btn_Finish'))
		WebUI.verifyElementPresent(findTestObject('Page_Checkout/lbl_Complete'), 10)
		
	}
}
