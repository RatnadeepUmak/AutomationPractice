package ratnadeepumak.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {
	public static void main(String args[]) throws IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testData\\Book1.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int totalRows = sheet.getLastRowNum();
		int totalCells = sheet.getRow(1).getLastCellNum();
		
		System.out.println("Row count : "+totalRows);
		System.out.println("Cell count : "+totalCells);
		
		for(int r = 0; r <= totalRows; r++) {
			XSSFRow cuurentRow = sheet.getRow(r);
			for(int c = 0; c < totalCells; c++) {
				XSSFCell cell = cuurentRow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();
	}
}
