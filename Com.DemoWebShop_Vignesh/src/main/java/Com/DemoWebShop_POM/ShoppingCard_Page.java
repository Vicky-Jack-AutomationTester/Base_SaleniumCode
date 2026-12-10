package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCard_Page {

	public ShoppingCard_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "termsofservice")
	private WebElement termsofserviceBtn;
	
	@FindBy(xpath = "//button[@value='checkout']")
	private WebElement checkOutBtn;

	public WebElement getTermsofserviceBtn() {
		return termsofserviceBtn;
	}

	public WebElement getCheckOutBtn() {
		return checkOutBtn;
	}

	

	
}
