package ExcelFileScenarios;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ReadFromExcel {
	
	File file;
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sh;
	XSSFRow row;
	XSSFCell cell;
	
	String fileName = "E:\\Sunita\\StarAgile\\StudyMaterial_ManualTesting\\Phase_1\\"
			+ "Web_Driver\\Sunita_SeleniumWorkspace\\SeleniumMavenProject\\myFirstExcel.xlsx";
	
	@Test
	public void readDataFromFile()
	{
		row = sh.getRow(0);
		cell = row.getCell(0);
		System.out.println("The first row first cell value is : " + cell.getStringCellValue());
	}
	
	@Test
	public void readCompliteData()
	{
		int totalRows = sh.getPhysicalNumberOfRows();
		int totalCells = sh.getRow(0).getPhysicalNumberOfCells();
		
		for(int r = 0; r< totalRows; r++) {
			
			row = sh.getRow(r);
			
			for(int c = 0; c<totalCells; c++) {		
				cell = row.getCell(c);
				System.out.print("  |  " + cell.getStringCellValue());
				}
			System.out.println("");
		}
	}
	
	@BeforeTest
	public void setupObjects() throws IOException
	{
		file = new File(fileName);
		fis = new FileInputStream(file);
		wb = new XSSFWorkbook(fis);
		sh = wb.getSheet("myFirstSheet");
	
	}
	
	@AfterTest
	public void closeObjects() throws IOException
	{
		wb.close();
		fis.close();
	}
	

}
