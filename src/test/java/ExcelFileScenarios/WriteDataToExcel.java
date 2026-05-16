package ExcelFileScenarios;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WriteDataToExcel {
	
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sh;
	XSSFRow row;
	XSSFCell cell;
	
	@BeforeTest
	public void setupFile() throws FileNotFoundException
	{
		file = new File("myTestExcel.xlsx");
		fos = new FileOutputStream(file);
		wb = new XSSFWorkbook();
		sh = wb.createSheet("TestSheet");
		
		
	}
	
	@Test
	public void WriteData() {
		//First Row
		row = sh.createRow(0);
		
		//First column
		cell = row.createCell(0);
		cell.setCellValue("Selenium");
		
		//Second column
		cell = row.createCell(1);
		cell.setCellValue("Maven");
		
		//Third column
		cell= row.createCell(2);
		cell.setCellValue("Java");
		
		//Second row
		row = sh.createRow(1);
		
		//First column
		cell = row.createCell(0);
		cell.setCellValue("C++");
		
		//Second column
		cell = row.createCell(1);
		cell.setCellValue("Python");
	}
	
	@AfterTest
	public void closeObjects() throws IOException {
		wb.write(fos);
		wb.close();
		fos.close();
	}
	
	

}
