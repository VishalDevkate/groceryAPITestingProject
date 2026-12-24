package googleMapsDummy;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdatePlace2 {
	@Test
	public void updatePlace() throws Throwable, Throwable {

		Properties prop =new Properties();
		prop.load(new FileInputStream("src\\test\\java\\googleMapsDummy\\googleMap.properties"));
		String payload_update="{\r\n"
				+ "\"place_id\":\""+prop.getProperty("placeID")+"\",\r\n"
				+ "\"address\":\"222, Cunningham Road\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}\r\n"
				+ "";
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String jsonbody = RestAssured.given().log().all().queryParam("key", "qaclick123")
								.contentType(ContentType.JSON)
								.body(payload_update)
		                     .when().put("/maps/api/place/update/json")
		                     .then().log().all().statusCode(200)
		                     .extract().body().asPrettyString();
		                     
		//System.out.println(jsonbody);
}
}
