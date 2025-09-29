package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

public class ExcelUtils {

	/* these are the variables to read data from for xlsx file
	static XSSFWorkbook workbook;
	static XSSFSheet sheet; */
	
	static HSSFWorkbook workbook;
	static HSSFSheet sheet; 

	//constructor
	public ExcelUtils(String excelPath, String sheetName){
		try {
			
			InputStream file = new FileInputStream(excelPath);
			//workbook = new XSSFWorkbook(excelPath); //XSSF is for xlsx file
			workbook = new HSSFWorkbook(new POIFSFileSystem(file)); //HSSF is for xls file
		    sheet = workbook.getSheet(sheetName);	
		} catch (Exception e) {
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}		
	}
	
	/* this main method will be called from a different class now
	public static void main(String[] args) {
		getRowCount();
		getCellData();	
	} */
	
	public static void getCellData(int rowNum, int colNum) {	
			/*String excelPath = "./data/TestData.xlsx";
			XSSFWorkbook workbook = new XSSFWorkbook(excelPath);
			XSSFSheet sheet = workbook.getSheet("Sheet1"); */

			/*to get the string cell value
			String value = sheet.getRow(1).getCell(0).getStringCellValue();
			System.out.println(value); */
			
			/*to get the numeric or decimal cell value
			double subjectidvalue = sheet.getRow(1).getCell(3).getNumericCellValue();
			System.out.println(subjectidvalue); */
			
			//to get either string or numeric or alphanumeric cell values using DataFormatter
			DataFormatter formatter = new DataFormatter();
			Object formattedvalue = formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
			System.out.println(formattedvalue);		
	}
	
	public static void getRowCount() {	
			/*String projDir = System.getProperty("user.dir");
			System.out.println(projDir);
			String excelPath = projDir+"/data/TestData.xlsx"; //another way to give the directory path to excel file if it's outside the project folder 
			String excelPath = "./data/TestData.xlsx";
			*/		
			int rowCount = sheet.getPhysicalNumberOfRows();
			System.out.println("No. of rows: "+rowCount);	
	}

}
