package business_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_element_FINAL {
WebDriver driver;
public Swag_labs_element_FINAL(WebDriver driver){
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//button[.='Finish']")
private WebElement Finish;
public WebElement getFinish() {
	return Finish;
}
public void Swag_labs_Final() {
	getFinish().click();
}
}
