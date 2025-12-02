package com.Demowebshop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.Demowebshop_POM.AddNewAddress;
import com.Demowebshop_POM.Addresses_Page;

public class Tc_002_Verify_User_is_able_to_Deleteaddress_or_not_Test extends Base_Test {
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(2000);
		webDriverUtility.javascriptScrollIntoView(driver, homepage.getAddressess());
		homepage.getAddressess().click();

		Thread.sleep(2000);
		Addresses_Page addressesPage = new Addresses_Page(driver);
		addressesPage.getDeleteBtn().click();
		
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(2000);
		webDriverUtility.webpageScreenshot(driver);
		


		Thread.sleep(2000);
		webDriverUtility.webpageScreenshot(driver);
	}

}
