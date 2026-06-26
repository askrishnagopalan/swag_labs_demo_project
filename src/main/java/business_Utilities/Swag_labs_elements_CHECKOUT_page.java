package business_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_elements_CHECKOUT_page {
	WebDriver driver;
	public Swag_labs_elements_CHECKOUT_page(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[.='Checkout']")
	private WebElement checkout;
	public WebElement getCheckout() {
		return checkout;
	}
	public void Swag_labs_Checkout() {
		checkout.click();
	}
}
