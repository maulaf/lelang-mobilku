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
import com.github.javafaker.Faker as Faker
import java.time.format.DateTimeFormatter as DateTimeFormatter
import java.time.LocalDate as LocalDate

Faker faker = new Faker()

String firstName = faker.name().firstName()
String lastName = faker.name().lastName()
String fullName = (firstName + ' ') + lastName
String birthPlace = faker.address().city()
String noKTP = faker.number().digits(16)
String address = faker.address().fullAddress()
String noTelp = faker.number().digits(10)
String companyName = 'Logique'
String companyAddress = faker.address().fullAddress()
String noTelpCompany = faker.number().digits(10)
String email = firstName + '@gmail.com'
String password = 'P@ssw0rd'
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

WebUI.verifyTextPresent("Info Nomor Rekening", false)