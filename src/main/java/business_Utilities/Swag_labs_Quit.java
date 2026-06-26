package business_Utilities;

import org.openqa.selenium.WebDriver;

public class Swag_labs_Quit {
	WebDriver driver;
	public Swag_labs_Quit(WebDriver driver){
		this.driver=driver;
	} 
	public void QQuit(){
	driver.quit();}
}
