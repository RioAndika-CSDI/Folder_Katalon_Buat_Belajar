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

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

WebUI.click(findTestObject('Object Repository/Login/a_Make Appointment'))

WebUI.setText(findTestObject('Object Repository/Login/input username'), 'John Doe')

WebUI.setText(findTestObject('Object Repository/Login/input password'), 'ThisIsNotAPassword')

WebUI.click(findTestObject('Object Repository/Login/button_Login'))

WebUI.delay(3)

if (WebUI.verifyElementPresent(findTestObject('Object Repository/Login/message error login'), 0, FailureHandling.OPTIONAL)) {
    println('message error di temukan')
} else if (WebUI.verifyElementPresent(findTestObject('Object Repository/Login/h2_Make Appointment'), 0, FailureHandling.OPTIONAL)) {
    println('login berhasil')
}

WebUI.closeBrowser()

