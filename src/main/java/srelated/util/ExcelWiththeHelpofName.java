package srelated.util;

import java.io.FileInputStream;

import javax.swing.plaf.basic.BasicArrowButton;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelWiththeHelpofName {

	public static String readcellValueThroughName(String sheetName,int rowNum,String colName) throws Exception {
		
		FileInputStream fis=new FileInputStream("");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sheet=wb.getSheet(sheetName);
		
		int colNum = -1;
		
		Row row=sheet.getRow(0);
		
		for(int i=0;i<row.getPhysicalNumberOfCells();i++) {
			Cell cell=row.getCell(i);
			if(cell.getStringCellValue().trim().equalsIgnoreCase(colName.trim())){
				colNum=i;
				break;
				
			}
		}
		
		 if (colNum == -1) {
		        throw new Exception("Column '" + colName + "' not found!");
		    }
		
		// Step C: Read cell from the found column index
		    Row row1 = sheet.getRow(rowNum);
		    Cell cell1 = row1.getCell(colNum);

		    DataFormatter formatter = new DataFormatter();
		    return formatter.formatCellValue(cell1);
		    
		
	}
}
