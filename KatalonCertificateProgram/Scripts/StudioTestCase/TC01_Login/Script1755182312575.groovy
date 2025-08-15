import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

/*
 * create Login test case for https://www.sacuedemo.com/
 */
// Open browser and navigate to the URL
WebUI.openBrowser('https://www.saucedemo.com/')

// Maximize the browser window
WebUI.maximizeWindow()

// Set text in the username field
WebUI.setText(findTestObject('Object Repository/Page_Login/input_Username'), 'standard_user')

// Set encrypted text in the password field
WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

// Click the login button
WebUI.click(findTestObject('Object Repository/Page_Login/button_Login'))

// Verify successful login by checking presence of a logout button or dashboard element
//WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Home/button_Logout'), 10)

// Close the browser
WebUI.closeBrowser()

