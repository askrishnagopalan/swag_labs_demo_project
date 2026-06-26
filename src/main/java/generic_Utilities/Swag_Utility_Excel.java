package generic_Utilities;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class Swag_Utility_Excel {
	public Object[][] Swag_Utility__Excel_Method() throws Throwable{
		FileInputStream xfile=new FileInputStream("./src\\test\\resources\\Swag.xlsx");
		Workbook workbook = WorkbookFactory.create(xfile);
		Sheet sheet= workbook.getSheet("Sheet1");
		Object[][] aaa=new Object[1][3];
		aaa[0][0] =sheet.getRow(1).getCell(0).getStringCellValue();
		aaa[0][1] =sheet.getRow(1).getCell(1).getStringCellValue();
		aaa[0][2] =sheet.getRow(1).getCell(2).getStringCellValue();
		workbook.close();
		return aaa;
		
	}
}
