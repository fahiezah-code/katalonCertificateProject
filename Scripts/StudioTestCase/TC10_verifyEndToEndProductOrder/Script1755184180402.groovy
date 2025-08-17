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
 * login to https://www.sacuedemo.com/
 * add Sauce Labs Bike Light
 * Naviage to Checkout page
 * add your information :FirstName, Last Name and Zip/Postal Code
 * Click on Continue button
 * verify added product name, quantity
 * verify payment information
 * verify shipping information
 * verify price total
 * Click on Finish
 * Check the successful message for order complet
 * 

*/
// Open browser and navigate to the URL
WebUI.openBrowser('https://www.sacuedemo.com/')

// Add Sauce Labs Bike Light to the cart
WebUI.click(findTestObject('Object Repository/ProductPage/button_AddToCart_SauceLabsBikeLight'))

// Navigate to the cart page
WebUI.click(findTestObject('Object Repository/Header/icon_Cart'))

// Click on Checkout button
WebUI.click(findTestObject('Object Repository/CartPage/button_Checkout'))

// Enter First Name
WebUI.setText(findTestObject('Object Repository/CheckoutPage/input_FirstName'), 'FirstName')

// Enter Last Name
WebUI.setText(findTestObject('Object Repository/CheckoutPage/input_LastName'), 'LastName')

// Enter Zip/Postal Code
WebUI.setText(findTestObject('Object Repository/CheckoutPage/input_PostalCode'), 'ZipPostalCode')

// Click on Continue button
WebUI.click(findTestObject('Object Repository/CheckoutPage/button_Continue'))

// Verify added product name
WebUI.verifyElementText(findTestObject('Object Repository/CheckoutOverviewPage/label_ProductName'), 'Sauce Labs Bike Light')

// Verify quantity
WebUI.verifyElementText(findTestObject('Object Repository/CheckoutOverviewPage/label_Quantity'), '1')

// Verify payment information is displayed
WebUI.verifyElementPresent(findTestObject('Object Repository/CheckoutOverviewPage/label_PaymentInformation'), 10)

// Verify shipping information is displayed
WebUI.verifyElementPresent(findTestObject('Object Repository/CheckoutOverviewPage/label_ShippingInformation'), 10)

// Verify price total is displayed
WebUI.verifyElementPresent(findTestObject('Object Repository/CheckoutOverviewPage/label_TotalPrice'), 10)

// Click on Finish button
WebUI.click(findTestObject('Object Repository/CheckoutOverviewPage/button_Finish'))

// Verify successful order completion message
WebUI.verifyElementText(findTestObject('Object Repository/CheckoutCompletePage/label_SuccessMessage'), 'THANK YOU FOR YOUR ORDER')









