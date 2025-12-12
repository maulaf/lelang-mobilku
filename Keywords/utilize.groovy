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
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

import java.awt.Robot
import java.awt.event.KeyEvent
import java.time.LocalDate

import com.kms.katalon.core.configuration.RunConfiguration


public class utilize {

	@Keyword
	def alertLogin() {
		
		WebUI.openBrowser('https://auction.lelangmobilku.co.id/')
		
		Robot robot = new Robot()

		// type username
		String username = 'jkt'
		for (char c : username.toCharArray()) {
			robot.keyPress((int)c)
			robot.keyRelease((int)c)
		}

		// tab to password
		robot.keyPress(KeyEvent.VK_TAB)
		robot.keyRelease(KeyEvent.VK_TAB)

		// type password
		String password = 'RsonSmW7UgLUKm9'
		for (char c : password.toCharArray()) {
			robot.keyPress((int)c)
			robot.keyRelease((int)c)
		}

		// press Enter
		robot.keyPress(KeyEvent.VK_ENTER)
		robot.keyRelease(KeyEvent.VK_ENTER)
	}
	
	@Keyword
	def verifyTextPresent(text) {
		WebUI.waitForPageLoad(0)
		WebUI.verifyTextPresent(text, false)
	}
	
	@Keyword
	def verifyElementVisible(tag, text) {
		//h2[text()='Deposit']		
		WebUI.verifyElementVisible(findTestObject('Object Repository/text', [('tag') : tag, ('text') : text]))
	}
	
	@Keyword
	def inputField(placeholder, value) {
		WebUI.setText(findTestObject('Object Repository/input', [('placeholder') : placeholder]), value)
	}
	
	@Keyword
	def inputTextArea(label, value) {
		WebUI.setText(findTestObject('Object Repository/textarea', [('label') : label]), value)
	}
	
	@Keyword
	def selectDatePicker(label) {
		WebUI.click(findTestObject('Object Repository/date-picker', [('date-picker') : label]))
		
		LocalDate now = LocalDate.now()
		int date = now.getDayOfMonth()
		
		String xpathDate = "//div[@class='dp__cell_inner dp__pointer dp__date_hover' and text()='$date']"
		WebUI.click(new TestObject().addProperty("xpath", ConditionType.EQUALS, xpathDate))
		
		CustomKeywords.'utilize.clickText'('span', 'Select')

		
	}
	
	@Keyword
	def selectOption(placeholder) {
		WebUI.click(findTestObject('Object Repository/listbox', [('placeholder') : placeholder]))
		WebUI.click(findTestObject('Object Repository/option', [('placeholder') : placeholder]))
	}
	
	@Keyword
	def navigateToPage(href) {
		WebUI.click(findTestObject('Object Repository/href', [('href') : href]))
	}
	
	@Keyword
	def clickButton(text) {
		WebUI.click(findTestObject('Object Repository/button', [('text') : text]))
		
	}
	
	@Keyword
	def clickText(tag, text) {
		WebUI.click(findTestObject('Object Repository/text', [('tag') : tag, ('text') : text]))
	}
	
	@Keyword
	def uploadFile(filePath) {
		//dir project
		def projectDir = RunConfiguration.getProjectDir()

		def path = projectDir + filePath

		WebUI.uploadFile(findTestObject('Object Repository/upload'), path)
	}
	
	@Keyword
	def tickCheckBox(text) {
		WebUI.check(findTestObject('Object Repository/checkbox', [('text') : text]))
	}
}
