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
 *  * create Login test case for https://www.sacuedemo.com/
 *  login TC is done,
 *  create a test case that
 *  search sauce labs backpack
 *  verify added product is same with searched product
 *  verify product and quantity in checkout page
 *
 */

// Navigate to the Sauce Demo homepage
WebUI.openBrowser('https://www.sacuedemo.com/')

// Set text in the search input to "sauce labs backpack"
WebUI.setText(findTestObject('Object Repository/input_search'), 'sauce labs backpack')

// Click the search button
WebUI.click(findTestObject('Object Repository/button_search'))

// Verify the searched product name is displayed and store it
String searchedProductName = WebUI.getText(findTestObject('Object Repository/product_name_sauce_labs_backpack'))

// Click on the product to go to its details page
WebUI.click(findTestObject('Object Repository/product_name_sauce_labs_backpack'))

// Click the Add to Cart button
WebUI.click(findTestObject('Object Repository/button_add_to_cart'))

// Click the shopping cart icon to go to the checkout page
WebUI.click(findTestObject('Object Repository/icon_shopping_cart'))

// Verify the product name in the cart matches the searched product name
String cartProductName = WebUI.getText(findTestObject('Object Repository/cart_product_name'))
WebUI.verifyMatch(cartProductName, searchedProductName, false)

// Verify the quantity of the product in the cart is 1
String cartProductQuantity = WebUI.getAttribute(findTestObject('Object Repository/cart_product_quantity'), 'value')
WebUI.verifyMatch(cartProductQuantity, '1', false)

// Close the browser
WebUI.closeBrowser()