package business_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_element_RELOGIN {
	WebDriver driver;
public Swag_labs_element_RELOGIN(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id="react-burger-menu-btn")
private WebElement Menu;
public WebElement getMenu() {
	return Menu;
}
@FindBy(id="logout_sidebar_link")
private WebElement Logout;
public WebElement getLogout() {
	return Logout;
}
public void Swag_labs_relogin() {
	Menu.click();
	Logout.click();
}
}
