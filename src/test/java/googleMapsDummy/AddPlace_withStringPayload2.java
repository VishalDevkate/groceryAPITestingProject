package googleMapsDummy;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class AddPlace_withStringPayload2 {
	
	@Test
	public void addplace() throws Throwable, Throwable {
		Properties prop =new Properties();
		prop.load(new FileInputStream("src\\test\\java\\googleMapsDummy\\googleMap.properties"));
		String payLoadForAddplace ="{\r\n"
        		+ "  \"location\": {\r\n"
        		+ "    \"lat\": -38.383494,\r\n"
        		+ "    \"lng\": 33.427362\r\n"
        		+ "  },\r\n"
        		+ "  \"accuracy\": 50,\r\n"
        		+ "  \"name\": \"BajajFinSer\",\r\n"
        		+ "  \"phone_number\": \"(+91) 983 893 3937\", \r\n"
        		+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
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
		prop.setProperty("placeID", placeID);
		FileOutputStream fop=new FileOutputStream("src\\test\\java\\googleMapsDummy\\googleMap.properties");
	    prop.store(fop, placeID);
	}
}
