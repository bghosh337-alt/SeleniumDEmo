package Datadriventetesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromMultipleRow {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
// TODO Auto-generated method stub
		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\M39.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet Sh = wb.getSheet("Sheet1");
		int rowcount = Sh.getLastRowNum();
		for (int row = 1; row <= rowcount; row++) {
			String productcategory = Sh.getRow(row).getCell(0).getStringCellValue();
			String productname = Sh.getRow(row).getCell(1).getStringCellValue();
			System.out.println(productcategory + "==" + productname);
		}
	}
}
