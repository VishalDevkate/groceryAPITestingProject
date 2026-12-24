package testngConcepts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class ParamWithExcel {
	@Test(dataProvider = "getdata")
	public void addPlace1(String cname, String phone, String address) {
		//given(), when(), then() for Addplace http req
		System.out.println("Company name is "+cname+" phone is"+phone+" address is "+address);
		
	}
	@DataProvider
	public Object[][] getdata() throws FileNotFoundException, IOException {
		XSSFWorkbook workbook =new XSSFWorkbook(new FileInputStream("src\\test\\java\\testngConcepts\\testData.xlsx"));
	   XSSFSheet sheet = workbook.getSheet("Sheet1");
	   int rowcount = sheet.getLastRowNum();
	   short colcount = sheet.getRow(1).getLastCellNum();
	   Object[][] obj=new Object[rowcount][colcount];
	   //Object obj[][]=new Object[rowcount][colcount];
	   DataFormatter df =new DataFormatter();
	   for(int i=1;i<=rowcount;i++) {
		   XSSFRow row = sheet.getRow(i);
		    for(int j=0;j<colcount;j++) {
		    	obj[i-1][j]= df.formatCellValue(row.getCell(j));
		    	
		    }
	   }
	   return obj;
	   
	}
}
