package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;
import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.Book_Page;
import Com.DemoWebShop_POM.CheckOut_Page;
import Com.DemoWebShop_POM.ShoppingCard_Page;



public class TC_003_Verify_User_Is_Able_To_Place_Order_Address_Or_Not_Test extends BaseTest{

			
	@Test
	public void placeOrder() throws IOException, InterruptedException 
	{
	
		homePage.getSearchTextField().sendKeys(fileutil.readDataFromPropertyFile("productName"));
		homePage.getSearchBtn().click();
		
		Book_Page bookPage=new Book_Page(driver);
		Thread.sleep(2000);
		webDriverUtil.javaScriptClick(driver, bookPage.getAddToCartBtn());
		bookPage.getShoppingCartBtn().click();
		
		
		ShoppingCard_Page cartPage=new ShoppingCard_Page(driver);
		cartPage.getTermsofserviceBtn().click();
		cartPage.getCheckOutBtn().click();
		
		CheckOut_Page checkOutPage=new CheckOut_Page(driver);
		checkOutPage.getContinueBtn().get(0).click();
		checkOutPage.getContinueBtn().get(1).click();
		checkOutPage.getContinueBtn().get(2).click();
		checkOutPage.getContinueBtn().get(3).click();
		checkOutPage.getContinueBtn().get(4).click();
		checkOutPage.getConfirmBtn().click();
		Thread.sleep(2000);
		webDriverUtil.captureWebPageScreenshot(driver);
	}

}
