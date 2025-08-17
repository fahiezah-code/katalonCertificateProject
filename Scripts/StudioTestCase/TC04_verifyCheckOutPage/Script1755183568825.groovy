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
 * log into https://www.sacuedemo.com/
 * add the product Sauce Labs Backpack
 * add the product Sauce Labs Bike Light
 * add the product Sauce Labs Bolt T-Shirt
 * navigate to checkout page
 * verify added products and quantity
 * at checkout page, need to add FirstName
 * add Last Name
 * add Postal Code
 * tap on Continue button
 */
// Navigate to the URL https://www.sacuedemo.com/
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.sacuedemo.com/')
// Add the product Sauce Labs Backpack to the cart
WebUI.click(findTestObject('Object Repository/Product_Sauce Labs Backpack/button_Add to cart'))
// Add the product Sauce Labs Bike Light to the cart
WebUI.click(findTestObject('Object Repository/Product_Sauce Labs Bike Light/button_Add to cart'))
// Add the product Sauce Labs Bolt T-Shirt to the cart
WebUI.click(findTestObject('Object Repository/Product_Sauce Labs Bolt T-Shirt/button_Add to cart'))
// Navigate to the checkout page
WebUI.click(findTestObject('Object Repository/Header/button_Cart'))
WebUI.click(findTestObject('Object Repository/Cart/button_Checkout'))
// Verify added products and quantity on checkout page
WebUI.verifyElementPresent(findTestObject('Object Repository/Checkout/item_Sauce Labs Backpack'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/Checkout/item_Sauce Labs Bike Light'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/Checkout/item_Sauce Labs Bolt T-Shirt'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/quantity_Sauce Labs Backpack'), '1')
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/quantity_Sauce Labs Bike Light'), '1')
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/quantity_Sauce Labs Bolt T-Shirt'), '1')
// Add First Name at checkout page
WebUI.setText(findTestObject('Object Repository/Checkout/input_FirstName'), 'FirstName')
// Add Last Name at checkout page
WebUI.setText(findTestObject('Object Repository/Checkout/input_LastName'), 'LastName')
// Add Postal Code at checkout page
WebUI.setText(findTestObject('Object Repository/Checkout/input_PostalCode'), '12345')
// Tap on Continue button
WebUI.click(findTestObject('Object Repository/Checkout/button_Continue'))

