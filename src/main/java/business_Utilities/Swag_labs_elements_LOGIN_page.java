package business_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_labs_elements_LOGIN_page {
	WebDriver driver;
public Swag_labs_elements_LOGIN_page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
      @FindBy(id="user-name")
      private WebElement USERNAME;
	  public WebElement getUSERNAME() {
		  return USERNAME;
	  }
	  @FindBy(id="password")
	  private WebElement PASSWORD;
	  public WebElement getPASSWORD() {
		  return PASSWORD;
	  }
	  @FindBy(id="login-button")
	  private WebElement LOGIN;
	  public WebElement getLOGIN() {
		  return LOGIN;
	  }
	  public void Swag_labs_login(String UN,String PWD) {
		  getUSERNAME().sendKeys(UN);
		  getPASSWORD().sendKeys(PWD);
		  getLOGIN().click();
	  }
}
