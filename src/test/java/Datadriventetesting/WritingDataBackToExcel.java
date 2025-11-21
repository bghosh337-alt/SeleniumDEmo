package Datadriventetesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataBackToExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// Open the Excel file for reading
        FileInputStream fis = new FileInputStream("src\\test\\resources\\M38.xlsx");

        // Create a workbook instance
        Workbook wb = WorkbookFactory.create(fis);

        // Access the sheet
        Sheet sh = wb.getSheet("Sheet1");

        // Access the specific row (example: 2nd row -> index 1)
        Row r = sh.getRow(1);

        // Create a new cell 4TH column
        Cell c = r.createCell(4);

        // Write data into the cell
        c.setCellValue("pass");

        // Open the file in output mode to save changes
        FileOutputStream fos = new FileOutputStream("./src\\test\\resources\\M38.xlsx");

        // Write and close
        wb.write(fos);
        wb.close();

        System.out.println("✅ Data written successfully to Excel file!");
    }
}
	


