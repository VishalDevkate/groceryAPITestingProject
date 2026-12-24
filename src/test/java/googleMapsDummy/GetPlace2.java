package googleMapsDummy;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetPlace2 {
	@Test
	public void getPlace() throws Throwable, Throwable {
		Properties prop =new Properties();
		prop.load(new FileInputStream("src\\test\\java\\googleMapsDummy\\googleMap.properties"));
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String jsonbody = RestAssured.given().log().all()
		                          .queryParam("key", "qaclick123")
		                          .queryParam("place_id", prop.getProperty("placeID"))
		                     .when().get("/maps/api/place/get/json")
		                     .then().statusCode(200)
		                     .extract().body().asPrettyString();
		System.out.println(jsonbody);
	}

}
