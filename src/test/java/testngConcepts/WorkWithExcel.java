package testngConcepts;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WorkWithExcel {
	public static void main(String[] args) throws Throwable, Throwable {
		
		XSSFWorkbook workbook =new XSSFWorkbook(new FileInputStream("src\\test\\java\\testngConcepts\\testData.xlsx"));
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int rowcount = sheet.getLastRowNum();
		System.out.println("row count ="+rowcount);
		short colcount = sheet.getRow(1).getLastCellNum();
		System.out.println("col count ="+colcount);
		DataFormatter df =new DataFormatter();
		for(int i=1;i<=rowcount;i++) {
			XSSFRow row = sheet.getRow(i);
			  for(int j=0;j<colcount;j++) {
				  //String value = row.getCell(j).getStringCellValue();   //IllegalStateException: Cannot get a STRING value from a NUMERIC cell while reading phoneNUmber
				  String value = df.formatCellValue(row.getCell(j));
				  System.out.println(value);
			  }
		}
		
	}
 
 
}
