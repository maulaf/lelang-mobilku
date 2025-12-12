import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable as GlobalVariable

import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import java.awt.Robot
import java.awt.event.KeyEvent

import java.awt.Toolkit
import java.awt.MouseInfo
import java.awt.Point

class NewTestListener {
	/**
	 * Executes before every test case starts.
	 * @param testCaseContext related information of the executed test case.
	 */
	@BeforeTestCase
	def sampleBeforeTestCase() {
		
		// ---------------- CONFIG ----------------
		String url = "https://auction.lelangmobilku.co.id"
		String username = "jkt"
		String password = "RsonSmW7UgLUKm9"
		int popupDelay = 3
		// ----------------------------------------
		
		// buka browser
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(url)
		
		// tunggu popup muncul
		WebUI.delay(popupDelay)
		
		println "STEP 1: Activating Chrome via AppleScript"
		try {
			Process p = Runtime.runtime.exec(["osascript", "-e", "tell application \"Google Chrome\" to activate"] as String[])
			p.waitFor()
		} catch(Exception e) {
			println "Failed to activate Chrome: " + e.message
		}
		
		// tunggu Chrome aktif
		Thread.sleep(600)
		
		// STEP 2 — klik area popup auth agar field username fokus
		// Popup Chrome biasanya berada ~110px dari top window
		println "STEP 2: Clicking authentication popup to give it focus"
		
		def screenSize = Toolkit.getDefaultToolkit().getScreenSize()
		int clickX = (int)(screenSize.width / 2)          // tengah layar (horizontal)
		int clickY = 150                                  // pos vertikal yang cocok untuk auth sheet
		
		Robot robot = new Robot()
		robot.setAutoDelay(50)
		
		// simpan posisi mouse
		Point originalMouse = MouseInfo.getPointerInfo().getLocation()
		
		// klik di posisi popup
		robot.mouseMove(clickX, clickY)
		robot.mousePress(java.awt.event.InputEvent.BUTTON1_DOWN_MASK)
		robot.mouseRelease(java.awt.event.InputEvent.BUTTON1_DOWN_MASK)
		robot.delay(250)
		
		// kembalikan mouse (opsional)
		robot.mouseMove(originalMouse.x as int, originalMouse.y as int)
		
		println "Popup should now be focused."
		
		// STEP 3 — fungsi mengetik sederhana
		def typeChar = { Robot r, char c ->
			int keyCode = KeyEvent.getExtendedKeyCodeForChar((int) c)
			boolean shift = Character.isUpperCase(c)
			if (shift) r.keyPress(KeyEvent.VK_SHIFT)
			r.keyPress(keyCode)
			r.keyRelease(keyCode)
			if (shift) r.keyRelease(KeyEvent.VK_SHIFT)
			r.delay(40)
		}
		
		def typeText = { Robot r, String text ->
			text.toCharArray().each { ch ->
				typeChar(r, ch)
			}
		}
		
		// STEP 4 — mulai mengetik username
		println "STEP 4: Typing username"
		Thread.sleep(300)
		typeText(robot, username)
		
		// STEP 5 — TAB ke password
		robot.keyPress(KeyEvent.VK_TAB)
		robot.keyRelease(KeyEvent.VK_TAB)
		Thread.sleep(200)
		
		// STEP 6 — typing password
		println "STEP 5: Typing password"
		typeText(robot, password)
		
		// STEP 7 — tekan ENTER untuk login
		println "STEP 6: Submitting login"
		robot.keyPress(KeyEvent.VK_ENTER)
		robot.keyRelease(KeyEvent.VK_ENTER)
		
		WebUI.delay(5)
		println "DONE."
		
	}
}