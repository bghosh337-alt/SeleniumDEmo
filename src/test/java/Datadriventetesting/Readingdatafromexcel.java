package Datadriventetesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Readingdatafromexcel {

	public static void main(String[] args) throws
		EncryptedDocumentException, IOException {
		FileInputStream fis=new
		FileInputStream("./src\\test\\resources\\M38.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet Sh = wb.getSheet("Sheet1");
		Row row = Sh.getRow(1);
		Cell cell = row.getCell(2);
		String data = cell.getStringCellValue();
		System.out.println(data);
		wb.close();

	}

}
