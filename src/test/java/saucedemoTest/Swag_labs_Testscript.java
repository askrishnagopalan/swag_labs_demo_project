package saucedemoTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base_class.Baseclass;
import business_Utilities.Swag_labs_element_ADDRESS_page;
import business_Utilities.Swag_labs_element_FINAL;
import business_Utilities.Swag_labs_elements_CHECKOUT_page;
import business_Utilities.Swag_labs_elements_PRODUCTLIST_page;
import generic_Utilities.Swag_Utility_Excel;

public class Swag_labs_Testscript extends Baseclass {
@DataProvider
public Object[][] Items_to_card() throws Throwable{
	Swag_Utility_Excel excel = new Swag_Utility_Excel();
	Object[][] excelData = excel.Swag_Utility__Excel_Method();
	return new Object[][]{{1,excelData[0][0],excelData[0][1],excelData[0][2]},
						 {2,excelData[0][0],excelData[0][1],excelData[0][2]},
						 {3,excelData[0][0],excelData[0][1],excelData[0][2]},
						 {4,excelData[0][0],excelData[0][1],excelData[0][2]},
						 {5,excelData[0][0],excelData[0][1],excelData[0][2]},
						 {6,excelData[0][0],excelData[0][1],excelData[0][2]}};
}
	@Test(dataProvider = "Items_to_card")
	public void SWAGTEST(int item,Object FN,Object LN,Object PC) throws Throwable {

		Swag_labs_elements_PRODUCTLIST_page adcart = new Swag_labs_elements_PRODUCTLIST_page(driver);
		adcart.Swag_labs_Add_to_cart_(item);

		Swag_labs_elements_CHECKOUT_page ee = new Swag_labs_elements_CHECKOUT_page(driver);
		ee.Swag_labs_Checkout();

		Swag_labs_element_ADDRESS_page CC = new Swag_labs_element_ADDRESS_page(driver);
		CC.Swag_labs_Address(FN,LN,PC);

		Swag_labs_element_FINAL FF = new Swag_labs_element_FINAL(driver);
		FF.Swag_labs_Final();
	}
}
