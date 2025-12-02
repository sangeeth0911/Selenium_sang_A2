package com.Demowebshop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.Demowebshop_POM.AddNewAddress;
import com.Demowebshop_POM.Addresses_Page;

public class Tc_001_Verify_User_is_able_to_add_address_or_not_Test extends Base_Test {
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(2000);
		webDriverUtility.javascriptScrollIntoView(driver, homepage.getAddressess());
		homepage.getAddressess().click();

		Thread.sleep(2000);
		Addresses_Page addressesPage = new Addresses_Page(driver);
		addressesPage.getAddNewBtn().click();

		AddNewAddress addNewAddressPage = new AddNewAddress(driver);

		addNewAddressPage.getFirstNameTextfield().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 0));
		addNewAddressPage.getLastNameTextfield().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 1));
		addNewAddressPage.getEmail_TextField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 2));

		webDriverUtility.SelectByVisibleText(addNewAddressPage.getCountry_DropDown(),
				fileUtility.readDataFromExcelFile("Sheet1", 1, 3));

		addNewAddressPage.getCity_Address().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 4));
		addNewAddressPage.getAdress1_TextField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 5));
		addNewAddressPage.getPostal_Code().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 6));
		addNewAddressPage.getPhoneNumber().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 7));
		addNewAddressPage.getSave_Btn().click();

		Thread.sleep(2000);
		webDriverUtility.webpageScreenshot(driver);
	}

}
