package com.DemoWebShop_GenericUtility;

public interface FrameWorkConstants {
	JavaUtility javaUtility = new JavaUtility();
	
	String propertyPath = "./src/test/resources/testdata/data.properties";
	
	String excelPath="./src/test/resources/testdata/testdata.xlsx";
	
	String screenShotPath="./Screenshots/"+javaUtility.localDateandTime()+".png";
	
	String reportsPath=".reports/"+javaUtility.localDateandTime()+".html";
	
	

}
