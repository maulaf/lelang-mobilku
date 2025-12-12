import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration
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
import org.openqa.selenium.Keys as Keys
import com.github.javafaker.Faker
import java.time.format.DateTimeFormatter
import java.time.LocalDate

public class userFlow {
	
	@Keyword
	def openApplication() {
		WebUI.openBrowser(GlobalVariable.URL)
		
		CustomKeywords.'utilize.alertLogin'()
		
		WebUI.maximizeWindow()
	}
	
	@Keyword
	def login() {
		CustomKeywords.'utilize.inputField'('Email', GlobalVariable.email)
		CustomKeywords.'utilize.inputField'('Password', GlobalVariable.password)
		CustomKeywords.'utilize.tickCheckBox'('Saya menyetujui')
		CustomKeywords.'utilize.clickButton'('Masuk')
	}
	

	@Keyword
	def inputDataDiri() {
		Faker faker = new Faker()
		
		String firstName = faker.name().firstName()
		String lastName = faker.name().lastName()
		String fullName = firstName + ' ' + lastName
		String birthPlace = faker.address().city()
		String noKTP = faker.number().digits(16)
		String address = faker.address().fullAddress()
		String noTelp = faker.number().digits(10)
		String companyName = "Logique"
		String companyAddress = faker.address().fullAddress()
		String noTelpCompany = faker.number().digits(10)
		String email = firstName + "@gmail.com"
		String password = "P@ssw0rd"
		String pathKTP = '/Images/images.jpeg'
		
		
		CustomKeywords.'utilize.inputField'('Nama Depan', firstName)
		
		CustomKeywords.'utilize.inputField'('Nama Belakang', lastName)
		
		CustomKeywords.'utilize.inputField'('Tempat Lahir', birthPlace)
		
		CustomKeywords.'utilize.selectDatePicker'('Tanggal Lahir*')
		
		CustomKeywords.'utilize.inputField'('Nomor KTP', noKTP)
		
		CustomKeywords.'utilize.uploadFile'(pathKTP)
		
		CustomKeywords.'utilize.tickCheckBox'('Berlaku seumur hidup')
		
		CustomKeywords.'utilize.selectOption'('Pilih Provinsi')
		
		CustomKeywords.'utilize.selectOption'('Pilih Kota')
		
		CustomKeywords.'utilize.inputTextArea'('Alamat Domisili*', address)
		
		CustomKeywords.'utilize.inputField'('Nomor Telepon', noTelp)
		
		CustomKeywords.'utilize.selectOption'('Pilih Pekerjaan')
		
		CustomKeywords.'utilize.inputField'('Nama Perusahaan', companyName)
		
		CustomKeywords.'utilize.inputTextArea'('Alamat Perusahaan', companyAddress)
		
		CustomKeywords.'utilize.inputField'('Nomor Telepon Perusahaan', noTelpCompany)
		
		CustomKeywords.'utilize.selectOption'('Jenis Kendaraan')
		
		CustomKeywords.'utilize.selectOption'('Pilih Kendaraan')
		
		CustomKeywords.'utilize.selectOption'('Pilih Tujuan')
		
		CustomKeywords.'utilize.inputField'('Email', email)
		
		CustomKeywords.'utilize.inputField'('Masukkan Kata Sandi Baru', password)
		
		CustomKeywords.'utilize.inputField'('Masukkan Ulang Kata Sandi Baru', password)
		
		CustomKeywords.'utilize.clickButton'('Selanjutnya')
		
	}
	
	@Keyword
	def inputDataPembayaran() {
		Faker faker = new Faker()
		
		String noRekening = faker.number().digits(10)
		String name = faker.name().firstName()
		
		CustomKeywords.'utilize.inputField'('Nomor Rekening', noRekening)
		CustomKeywords.'utilize.selectOption'('Pilih Bank')
		CustomKeywords.'utilize.inputField'('Nama Pemilik Rekening', name)
		CustomKeywords.'utilize.selectOption'('Pilih Sumber Tabungan')
		CustomKeywords.'utilize.selectOption'('Pilih Metode Pembayaran')
		CustomKeywords.'utilize.clickButton'('Daftar')
		
		
	}
}
