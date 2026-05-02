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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:8080/login')

WebUI.setText(findTestObject('Page_Login/input_Username'), 'Alice')

WebUI.setEncryptedText(findTestObject('Page_Login/input_Password'), 'f7IgQFd4qQo=')

WebUI.click(findTestObject('Page_Login/button_btn'))

WebUI.setText(findTestObject('Page_Home/input_Title'), 'New Post')

WebUI.setText(findTestObject('Page_Home/input_Description'), 'Description')

WebUI.setText(findTestObject('Page_Home/textarea_body'), 'Text')

WebUI.click(findTestObject('Page_Home/button_Add Post'))

WebUI.verifyElementPresent(findTestObject('Page_Home/a_New Post'), 0)

WebUI.verifyElementPresent(findTestObject('Page_Home/p_Description'), 0)

WebUI.click(findTestObject('Page_Home/a_New Post'))

WebUI.click(findTestObject('Page_/a_Back'))

