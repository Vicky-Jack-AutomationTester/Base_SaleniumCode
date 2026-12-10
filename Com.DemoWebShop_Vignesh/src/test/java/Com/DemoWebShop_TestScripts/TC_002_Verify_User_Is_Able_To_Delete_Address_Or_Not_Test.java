package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Addresses_Page;
import Com.DemoWebShop_POM.NewAddresses_Page;


public class TC_002_Verify_User_Is_Able_To_Delete_Address_Or_Not_Test extends BaseTest{

			
	@Test
	public void deleteAddress() throws InterruptedException, IOException
	{
		
		webDriverUtil.javaScriptClick(driver, homePage.getAddressBtn());
		
		Addresses_Page addressPage=new Addresses_Page(driver);
		addressPage.getdeleteBtn().get(0).click();
		
		
		webDriverUtil.javaScriptConfirmPopup(driver);
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		
		webDriverUtil.captureWebPageScreenshot(driver);
	}

}
