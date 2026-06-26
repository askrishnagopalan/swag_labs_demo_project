package business_Utilities;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Swag_labs_elements_PRODUCTLIST_page {
	WebDriver driver;
	int total;
	public Swag_labs_elements_PRODUCTLIST_page(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
@FindBy(xpath="//div[@class='inventory_item']//button")
private List<WebElement> Cartbutton;
public List <WebElement> getCartbutton() {
	return Cartbutton;
}
@FindBy(id="shopping_cart_container") 
private WebElement Carts;
public WebElement getCarts() {
	return Carts;
}
@FindBy(xpath="//span[@class='shopping_cart_badge']")
private WebElement Cartcount;
public WebElement getCartcount() {
	return Cartcount;
}
@FindBy(xpath="//span[@class='active_option']")
private WebElement AtoZ;
public WebElement getAtoZ() {
	return AtoZ;
}
@FindBy(id="react-burger-menu-btn")
private WebElement Menu;
public WebElement getMenu() {
	return Menu;
}
@FindBy(id="inventory_sidebar_link")
private WebElement Allitem;
public WebElement getAllitem() {
	return Allitem;
}
@FindBy(id="about_sidebar_link")
private WebElement About;
public WebElement getAbout() {
	return About;
}
@FindBy(id="logout_sidebar_link")
private WebElement Logout;
public WebElement getLogout() {
	return Logout;
}
@FindBy(id="reset_sidebar_link")
private WebElement ResetAppStatus;
public WebElement getResetAppStatus() {
	return ResetAppStatus;
}

public void Swag_labs_Add_to_cart_(int a) throws Throwable {
		for(int i=0;i<a;i++) {
			Cartbutton.get(i).click();
			Thread.sleep(1000);
		}
		Thread.sleep(2000);
		Assert.assertEquals(getCartcount().getText(), String.valueOf(a));
		System.out.println("Clicked "+a+" product");
		getCarts().click();
	}
	
}
