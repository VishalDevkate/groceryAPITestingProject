package googleMapsDummy;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class DeletePlace2 {
	
	@Test
	public void deleteplace() throws Throwable, Throwable {
		
	Properties prop =new Properties();
	prop.load(new FileInputStream("src\\test\\java\\googleMapsDummy\\googleMap.properties"));
	String payload_delete="{\r\n"
			+ "    \"place_id\":\""+prop.getProperty("placeID")+"\"\r\n"
			+ "}\r\n"
			+ "";
	RestAssured.baseURI="https://rahulshettyacademy.com";
	String jsonbody = RestAssured.given().log().all().queryParam("key", "qaclick123")
	        .body(payload_delete)            
			.when().delete("/maps/api/place/delete/json")
	                     .then().statusCode(200)
	                      .extract().body().asPrettyString();
	
	System.out.println(jsonbody);
	
}

}
