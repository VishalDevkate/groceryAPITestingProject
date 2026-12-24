package googleMapsDummy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hamcrest.Matchers;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class AddPlace_withStringPayload_paramWithExcel {
	
	@Test(dataProvider = "getdata2")
	public void addplace2(String cname, String phone, String address) {
		String payLoadForAddplace ="{\r\n"
        		+ "  \"location\": {\r\n"
        		+ "    \"lat\": -38.383494,\r\n"
        		+ "    \"lng\": 33.427362\r\n"
        		+ "  },\r\n"
        		+ "  \"accuracy\": 50,\r\n"
        		+ "  \"name\": \""+cname+"\",\r\n"
        		+ "  \"phone_number\": \"(+91) "+phone+"\", \r\n"
        		+ "  \"address\": \""+address+"\",\r\n"
        		+ "  \"types\": [\r\n"
        		+ "    \"shoe park\",\r\n"
        		+ "    \"shop\"\r\n"
        		+ "  ],\r\n"
        		+ "  \"website\": \"http://google.com\",\r\n"
        		+ "  \"language\": \"French-IN\"\r\n"
        		+ "}\r\n"
        		+ "";
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String jbody = RestAssured.given().relaxedHTTPSValidation().queryParam("key", "qaclick123")
		                    .body(payLoadForAddplace)
		                    .when().post("/maps/api/place/add/json")
		                    .then().log().all().statusCode(200)
		                    .header("server", Matchers.equalTo("Apache/2.4.52 (Ubuntu)"))		                    
		                    .extract().body().asPrettyString();
		   
		JsonPath js=new JsonPath(jbody);
		String placeID = js.getString("place_id");
		System.out.println("place id ="+placeID);
	}
	
	@DataProvider
	public Object[][] getdata2() throws FileNotFoundException, IOException {
		XSSFWorkbook workbook =new XSSFWorkbook(new FileInputStream("src\\test\\java\\testngConcepts\\testData.xlsx"));
	   XSSFSheet sheet = workbook.getSheet("Sheet1");
	   int rowcount = sheet.getLastRowNum();
	   short colcount = sheet.getRow(1).getLastCellNum();
	   Object obj[][]=new Object[rowcount][colcount];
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
