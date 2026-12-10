package Com.DemoWebShop_GenericUtility;

public interface FrameWorkConstants {

	JavaUtility javaUtil=new JavaUtility();
	
	static String propertyFilePath="./src/test/resources/testData/data.properties";
	
	static String excelFilePath="./src/test/resources/testData/addressData.xlsx";
	
	// end of the / is mandatory ("./screenshots/")
	static String screenshotPath="./screenshots/" + javaUtil.localDateAndtime() + ".png";
	
	static String reportsPath="./reports/" + javaUtil.localDateAndtime() + ".html";
}
