package business_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_element_ADDRESS_page {
public WebDriver driver;
public Swag_labs_element_ADDRESS_page(WebDriver driver){
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id="first-name")
private WebElement Firstname;
public WebElement getFirstname() {
	return Firstname;
}
@FindBy(id="last-name")
private WebElement Latename;
public WebElement getLastname() {
	return Latename;}
@FindBy(id="postal-code")
private WebElement Code;
public WebElement getCode() {
		return Code;
}
@FindBy(id="continue")
private WebElement Continue;
public WebElement getContinue() {
		return Continue;
		}

public void Swag_labs_Address(Object FN,Object LN,Object PC) throws Throwable {
	getFirstname().sendKeys(""+FN);
	getLastname().sendKeys(""+LN);
	getCode().sendKeys(""+PC);
	getContinue().click();
}
}
