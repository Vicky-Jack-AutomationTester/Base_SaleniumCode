package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Addresses_Page;
import Com.DemoWebShop_POM.NewAddresses_Page;


public class TC_001_User_Is_Able_To_Add_Address_Or_Not_Test extends BaseTest{

	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException
	{
		System.out.println("Hi Team");
		webDriverUtil.javaScriptClick(driver, homePage.getAddressBtn());
		
		Addresses_Page addressesPage=new Addresses_Page(driver);
		webDriverUtil.javaScriptClick(driver, addressesPage.getaddNewBtn());
		
		NewAddresses_Page addAddressPage=new NewAddresses_Page(driver);
		addAddressPage.getFirstNameTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 0));
		addAddressPage.getLastNameTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 1));
		addAddressPage.getEmailTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 2));
		
		webDriverUtil.selectByVisibleText(addAddressPage.getCountryDropDown(), fileutil.readDataFromExcelFile("sheet1", 1, 3));
		
		addAddressPage.getCityTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 4));
		addAddressPage.getAddress1TextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 5));
		addAddressPage.getZipPostalTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 6));
		addAddressPage.getPhoneNumberTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 7));
		addAddressPage.getSaveBtn().click();
		
		Thread.sleep(2000);
		webDriverUtil.captureWebPageScreenshot(driver);
		
	}

}
