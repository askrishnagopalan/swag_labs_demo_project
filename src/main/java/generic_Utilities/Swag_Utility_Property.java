package generic_Utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class Swag_Utility_Property {
	public String swag_property(String key) throws Throwable {
	FileInputStream util=new FileInputStream("./src\\test\\resources\\Swaglab.properties.txt");
	Properties pro= new Properties();
	pro.load(util);
	String data = pro.getProperty(key);
	return data;
	}
}
