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
 *  verify added product is same with searched produce
 * 
 */
// Navigate to the Sauce Demo homepage
WebUI.openBrowser('https://www.saucedemo.com/')
// Set username field with valid username
WebUI.setText(findTestObject('Object Repository/input_username'), 'standard_user')
// Set password field with valid password
WebUI.setText(findTestObject('Object Repository/input_password'), 'secret_sauce')
// Click the login button
WebUI.click(findTestObject('Object Repository/button_login'))
// Verify the products page is loaded by checking the presence of the product filter dropdown
WebUI.verifyElementPresent(findTestObject('Object Repository/select_product_sort_container'), 10)
// Set the search keyword
String searchKeyword = 'Sauce Labs Backpack'
// Click on the product named 'Sauce Labs Backpack' to view details
WebUI.click(findTestObject('Object Repository/product_name_Sauce Labs Backpack'))
// Get the product name text on the product detail page
String productName = WebUI.getText(findTestObject('Object Repository/product_detail_name'))
// Verify the product name matches the search keyword
WebUI.verifyMatch(productName, searchKeyword, false)
// Click the add to cart button for the product
WebUI.click(findTestObject('Object Repository/button_add_to_cart'))
// Click the shopping cart icon to go to the cart page
WebUI.click(findTestObject('Object Repository/shopping_cart_link'))
// Get the product name in the cart
String cartProductName = WebUI.getText(findTestObject('Object Repository/cart_item_name'))
// Verify the product in the cart matches the searched product
WebUI.verifyMatch(cartProductName, searchKeyword, false)
// Close the browser
WebUI.closeBrowser()
