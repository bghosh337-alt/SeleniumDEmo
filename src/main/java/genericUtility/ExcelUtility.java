package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.EncryptedDocumentException;

public class ExcelUtility {

    
	public String readDataFromExcelFile(String sheetName, int rownum, int cellnum)
            throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("./src\\test\\resources\\M38.xlsx");
        Workbook book = WorkbookFactory.create(fis);
        Sheet sh = book.getSheet(sheetName);
        String data = sh.getRow(rownum).getCell(cellnum).getStringCellValue();
        return data;
    }

    public int getLastRowNum(String sheetName) throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("./src\\test\\resources\\M38.xlsx");
        Workbook book = WorkbookFactory.create(fis);
        Sheet sh = book.getSheet(sheetName);
        int rowcount = sh.getLastRowNum();
        return rowcount;
    }
}